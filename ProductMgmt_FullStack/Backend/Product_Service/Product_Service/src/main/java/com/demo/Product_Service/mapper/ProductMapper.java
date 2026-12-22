package com.demo.Product_Service.mapper;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import com.demo.Product_Service.dto.ProductDto;
import com.demo.Product_Service.model.Product;

public class ProductMapper {
	
	public static Product mapToProduct(ProductDto p) {
		return new Product(p.getPid() , p.getPname(), p.getQty(),p.getPrice(),
				LocalDate.parse(p.getLdtstr(), DateTimeFormatter.ofPattern("dd/MM/yyyy")),p.getCid());
		
	}
	
	
	public static ProductDto mapToProductDto(Product prod) {
		if (prod.getMfgdate()==null) {
			return new ProductDto(prod.getPid(),prod.getPname(),prod.getQty(),prod.getPrice(),null,prod.getCid());
		}
		return new ProductDto(prod.getPid(),prod.getPname(),prod.getQty(),prod.getPrice(),
				prod.getMfgdate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),prod.getCid());
	}
	

	
}
