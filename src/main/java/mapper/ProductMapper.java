package mapper;

import model.dto.ProductDTO;
import model.entities.Product;

public class ProductMapper {

    public static Product mapToEntity(ProductDTO productDTO) {
        return new Product(productDTO.getId(), productDTO.getName(), productDTO.getDescription(), productDTO.getPrice());
    }

    public static ProductDTO mapToDTO(Product product) {
        return new ProductDTO(product.getId(), product.getName(), product.getDescription(), product.getPrice());
    }
}
