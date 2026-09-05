package app;

import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import articles.Article;
import articles.NonSubventionne;
import articles.Subventionne;
import recus.LigneRecu;
import recus.Recu;
import unites.Kilo;
import unites.PaquetDeTrois;
import unites.Piece;
import unites.UniteMesure;

/**
 * Simple text-menu front-end for the Point-of-Sale Receipt system.
 * Lets you register articles (subsidised or not), build a receipt line by
 * line, print it, and export it as a small standalone HTML receipt.
 */
public class App {

    private static final Scanner sc = new Scanner(System.in);
    private static final List<Article> articles = new ArrayList<>();
    private static final Recu recu = new Recu();

    // NOTE: NonSubventionne.calculerPrix() picks its pricing rule by checking
    // getClass().getSimpleName() on this object, so we must pass real Piece /
    // Kilo / PaquetDeTrois instances here rather than plain lambdas (a lambda's
    // class name would never match, silently falling through to the "else"
    // branch - that was a latent bug in the original Recu.main() demo).
    private static final UniteMesure PIECE = new Piece();
    private static final UniteMesure KILO = new Kilo();
    private static final UniteMesure PAQUET_DE_TROIS = new PaquetDeTrois();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("\n=== Point of Sale Receipt ===");
            System.out.println("1) Add an article");
            System.out.println("2) Add a line to the receipt");
            System.out.println("3) Print the receipt");
            System.out.println("4) Export the receipt as HTML");
            System.out.println("0) Quit");
            System.out.print("> ");
            switch (sc.nextLine().trim()) {
                case "1" -> addArticle();
                case "2" -> addLine();
                case "3" -> System.out.println(recu);
                case "4" -> exportHtml();
                case "0" -> running = false;
                default -> System.out.println("Not a valid option.");
            }
        }
        System.out.println("Bye!");
    }

    private static void addArticle() {
        System.out.print("Article code: ");
        String code = sc.nextLine().trim();
        System.out.print("Article name: ");
        String nom = sc.nextLine().trim();
        float prix = readFloat("Unit price: ");
        boolean subsidised = readYesNo("Is it subsidised (subventionne)? (y/n): ");

        if (subsidised) {
            System.out.print("Unit label (e.g. 'kg', 'unit'): ");
            String unite = sc.nextLine().trim();
            articles.add(new Subventionne(code, nom, prix, unite));
        } else {
            System.out.println("Pricing rule: 1) per piece  2) per kilo (2% off)  3) pack of 3");
            int rule = readInt("> ");
            UniteMesure unite = switch (rule) {
                case 2 -> KILO;
                case 3 -> PAQUET_DE_TROIS;
                default -> PIECE;
            };
            articles.add(new NonSubventionne(code, nom, prix, unite));
        }
        System.out.println("Added article " + code + ".");
    }

    private static void addLine() {
        if (articles.isEmpty()) {
            System.out.println("Add at least one article first.");
            return;
        }
        for (int i = 0; i < articles.size(); i++) {
            System.out.println("  " + (i + 1) + ") " + articles.get(i));
        }
        int a = readInt("Article number: ");
        float qte = readFloat("Quantity: ");
        recu.ajouterLigne(new LigneRecu(articles.get(a - 1), qte));
        System.out.println("Line added.");
    }

    /**
     * Exports the current receipt to receipt.html. Uses reflection to reach
     * Recu's private "lignes" array since the original class doesn't expose
     * an iterator over its lines.
     */
    private static void exportHtml() {
        try {
            Field f = Recu.class.getDeclaredField("lignes");
            f.setAccessible(true);
            LigneRecu[] lignes = (LigneRecu[]) f.get(recu);

            StringBuilder rows = new StringBuilder();
            for (LigneRecu l : lignes) {
                if (l != null) {
                    rows.append("<tr><td>").append(l.getArticle())
                            .append("</td><td style='text-align:right'>")
                            .append(String.format("%.2f", l.getTotalLigne()))
                            .append("</td></tr>\n");
                }
            }

            String html = "<!DOCTYPE html>\n<html><head><meta charset='utf-8'>"
                    + "<title>Receipt</title>"
                    + "<style>body{font-family:monospace;max-width:400px;margin:2rem auto}"
                    + "table{width:100%;border-collapse:collapse}"
                    + "td,th{padding:4px;border-bottom:1px dashed #999}"
                    + "h1{font-size:1.2rem;text-align:center}</style></head><body>"
                    + "<h1>Receipt</h1><table><tr><th>Article</th><th>Total</th></tr>"
                    + rows + "</table><hr>" + recu.toString().replace("\n", "<br>")
                    + "</body></html>";

            try (FileWriter w = new FileWriter("receipt.html")) {
                w.write(html);
            }
            System.out.println("Exported to receipt.html");
        } catch (ReflectiveOperationException | IOException e) {
            System.out.println("Could not export receipt: " + e.getMessage());
        }
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(sc.nextLine().trim());
    }

    private static float readFloat(String prompt) {
        System.out.print(prompt);
        return Float.parseFloat(sc.nextLine().trim());
    }

    private static boolean readYesNo(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim().equalsIgnoreCase("y");
    }
}
