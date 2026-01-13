/**
 * 
 * @author Fernando
 * 
 */

package israel;

/**
 * La clase RestauranteIsrael gestiona el stock y los comensales del restaurante Israel
 * 
 * @author Fernando fernández
 * @version 1.0
 */

public class RestauranteIsrael {
	
	/**
	 * Representa el horario de apertura del restaurante
	 */
	public String horario;
	private int patatas;
	private int calamares;
	private static RestauranteIsrael miRestaurante;
	/**
	 * Constructor para la clase restaurante Israel
	 * @param a Representa el stock de patatas inicial
	 * @param b Representa el stock de calamares inicial
	 */
	public RestauranteIsrael(int a, int b) {
		this.setPatatas(a);
		this.setCalamares(b);
	}
	
	/**
	 * Método por el que se calcula el numero de raciones por el que se calcula el stock existente 
	 * @return Devuelve el numero de raciones de patatas
	 */
	int cantP() {
		int a = this.getPatatas() * 3;
		return a;
	}
	
	/**
	 * Método por el que se calcula el numero de raciones por el que se calcula el stock existente 
	 * @return Devuelve el numero de raciones de calamares
	 */
	int cantC() {
		int ch = this.getCalamares() * 6;
		return ch;
	}
	
	/**
	 * Método por el que se añade al stock de calamares una cantidad de calamares existente
	 * @param c La cantidad de calamares que se añaden al stock
	 */
	public void addCalamares(int c) {
		this.setCalamares(this.getCalamares() + c);
	}
	
	/**
	 * Método por el que se añade al stock de patatas una cantidad de patatas existente
	 * @param c La cantidad de patatas que se añaden al stock
	 */
	public void addPatatas(int d) {
		this.setPatatas(this.getPatatas() + d);
	}
	/**
	 * 
	 * @hidden
	 */
	public static void main(String[] args) {
		miRestaurante = new RestauranteIsrael(50, 60);
		System.out.println("Cantidad de calamares: " + miRestaurante.getCalamares());
		System.out.println("Cantidad de patatas: " + miRestaurante.getPatatas());
		calculaComensales(miRestaurante);
		miRestaurante.addCalamares(1);
		miRestaurante.addPatatas(80);
		System.out.println("\nPedido Recibido!! Stock actual: ");
		System.out.println(miRestaurante.getPatatas() + " patatas.\n" + miRestaurante.getCalamares() + " calamares");
		calculaComensales(miRestaurante);
	}

	/**
	 * Método que calcula el numero de comensales en funcion de las raciones disponibles existentes
	 * @param r1 Representa el restaurante del que se desea conocer el numero de comensales que puede antender
	 */
	public static void calculaComensales(RestauranteIsrael r1) {
		if (r1.cantP() <= r1.cantC()) {
			System.out.println(
					"\nIsrael puede dar de comer a " + r1.cantP() + " personas con raciones de patatas máximo");
		} else {
			System.out.println(
					"\nIsrael puede dar de comer a " + r1.cantC() + " personas con raciones de calamares máximo");
		}
	}

	/**
	 * Método el cual nos permite acceder a la vista del stock restante de las existencias de calamares
	 * @return Opción la cuál nos devuelve el stock
	 */
	public int getCalamares() {
		return calamares;
	}
	
	/**
	 * Método el cual nos permite actualizar en la clase test el stock de los calamares restantes
	 * @param calamares Parámetro utilizado para actualizar el stock
	 */
	public void setCalamares(int calamares) {
		this.calamares = calamares;
	}
	
	/**
	 * Método el cual nos permite acceder a la vista del stock restante de las existencias de calamares
	 * @return Opción la cuál nos decuelve el stock
	 */
	public int getPatatas() {
		return patatas;
	}

	/**
	 * Método el cual nos permite actualizar en la clase test el stock de los calamares restantes
	 * @param patatas Parámetro utilizado para actualizar el stock
	 */
	public void setPatatas(int patatas) {
		this.patatas = patatas;
	}
}