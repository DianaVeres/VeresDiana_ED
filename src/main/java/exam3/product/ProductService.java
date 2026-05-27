package exam3.product;


public interface ProductService {
    Product findByName(String name);
    Category setCategory(Product product, Category category) throws SameCategoryException;
}
