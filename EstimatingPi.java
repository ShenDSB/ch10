public class EstimatingPi{
	
	
	
	public static void main (String[] args){
		Fraction MILU = new Fraction(355, 113);
		final double EPSILON = Math.abs( Math.PI - MILU.toDouble() );
		int denum = 1, num = 3;
		
		while (true){
			Fraction f = new Fraction(num,denum);
			if (Math.PI>f.toDouble()){
				num++;
			}
			if (Math.PI<f.toDouble()){
				denum++;
			}
			if (Math.abs(Math.PI - f.toDouble()) < EPSILON){
				System.out.println(f.getNum()+"/"+f.getDenum());
				break;
			}
		}
		
	}
}
