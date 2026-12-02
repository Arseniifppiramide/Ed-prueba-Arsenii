

public class Galleta{
	private int gramos;
	private boolean conCoco = false;	
	public Galleta(){
		this.gramos = 100;
		}
	public Galleta(int gramos){
		this.gramos = gramos;
		}
	public Galleta(int gramos, boolean conCoco){
		this.gramos = gramos;
		this.conCoco = conCoco;
		}
		
		public String toString(){
			String textoConCoco = "no";
			if(conCoco){
				textoConCoco = "si";
			}
			return "soy un galleta " + gramos+ " "  + textoConCoco + " cocholate";
		}
	
}
