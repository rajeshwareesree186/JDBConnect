package UniqueProductHashSet;

public class Main {
    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        dao.retrieveProducts();

        System.out.println("\nAll Products:");
        dao.displayProducts();

        System.out.println("\nUnique Categories:");
        dao.displayCategories();

        System.out.println("\nSearch Category:");
        dao.searchCategory("electronics");

        System.out.println("\nAdd New Category:");
        dao.addCategory("sports");

        System.out.println("\nCategories After Adding:");
        dao.displayCategories();

        System.out.println("\nRemove Category:");
        dao.removeCategory("books");

        System.out.println("\nFinal Categories:");
        dao.displayCategories();

        System.out.println();
        dao.totalCategories();
    }
}