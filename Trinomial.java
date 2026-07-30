public class Trinomial extends Polynomial{

  private int leadCoefficent; 
  private int middleCoefficent; 
  private int lastCoefficent; 

  public Trinomial(int d, int ld, int md, int last){
    super(d, 3);
    leadCoefficent = ld;
    middleCoefficent = md;
    lastCoefficent = last;
  }
  
  public int getLeadCoefficent(){
    return leadCoefficent;
  }

  public int getMiddleCoefficent(){
    return middleCoefficent;
  }

  public int getLastCoefficent(){
    return lastCoefficent;
  }

  public String toString(){
    return super.toString() + " Lead Coefficent: " + leadCoefficent + " Middle Coefficent: " + 
    middleCoefficent + " Last Coefficent: " + lastCoefficent;
  }

  public boolean equals(Trinomial other){
    if(super.equals(other) && leadCoefficent == other.getLeadCoefficent() &&     
    middleCoefficent == other.getMiddleCoefficent() && lastCoefficent == 
    other.getLastCoefficent()){
      return true;
    }
    else{
      return false;
    }
  }
}
