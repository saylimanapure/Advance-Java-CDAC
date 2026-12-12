package com.demo.mapper;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import com.demo.dto.ProductDto;
import com.demo.model.Product;

public class ProductMapper {
	
	private static final String imageURL =" http://localhost:8080/SpringProductCrudWebService/product/products/image/ ";
	
	public static ProductDto toDto(Product p) {
		
		ProductDto pdto = new ProductDto();
		pdto.setPid(p.getPid());
		pdto.setPname(p.getPname());
		pdto.setQty(p.getQty());
		pdto.setPrice(p.getPrice());
		
		pdto.setMfgdate(p.getMfgdate().toString());
		
		pdto.setCid(p.getCid());
		
		if(p.getImagefilename()!=null) {
			pdto.setImageUrl(imageURL +p.getImagefilename());
			
		}	
		return pdto ;
		
	}
	
	public static Product toEntity(ProductDto pdto) {
		Product p = new Product();
		p.setPid(pdto.getPid());
		p.setPname(pdto.getPname());
		p.setQty(pdto.getQty());
		p.setPrice(pdto.getPrice());
		p.setCid(pdto.getCid());
		
		if(pdto.getMfgdate()!=null && !pdto.getMfgdate().isEmpty()) {
			p.setMfgdate(LocalDate.parse(pdto.getMfgdate(),DateTimeFormatter.ofPattern("yyyy-MM-dd")));
		}
		return p;
				
	}
	
	
	
	
	

}
