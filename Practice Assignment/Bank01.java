public class Bank01
{
	private long accnum;
	private String acchname;
	private double accbal;

	public void setAccNum(long Accnum){
		this.accnum=accnum;
	}

	public long getAccNum(){
		return this.accnum;
	}
    public void setAcchname(String Acchname){
		this.acchname=acchname;
	}

	public String getAcchname(){
		return this.acchname;
	}

	public void setAccBal(double Accbal){
		this.accbal=accbal;
	}

	public double getAccBal(){
		return this.accbal;
	}

	public void display(){
		System.out.println(accnum);
		System.out.println(acchname);
		System.out.println(accbal);
	}
}

