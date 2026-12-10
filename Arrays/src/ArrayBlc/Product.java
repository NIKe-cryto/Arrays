package ArrayBlc;

public record Product (int id,String name,double price) implements Comparable<Product>{

	@Override
	public int compareTo(Product product) {
		
		return (int)(this.price-product.price);
	}
	

}
