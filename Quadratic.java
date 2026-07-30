public class Quadratic extends Trinomial{
  public int discriminant;

  public Quadratic(int a, int b, int c){
    super(2,a,b,c);
    discriminant = (int)Math.pow(b,2) - 4*a*c;
  }

  public boolean hasRealSolutions(){
    if(discriminant >= 0){
      return true;
    }
    else{
      return false;
    }
  }

  public double firstZero(){
    return (Math.pow(discriminant,.5) + 
    -1*super.getMiddleCoefficent())/(2*super.getLeadCoefficent());
  }

  public double secondZero(){
    return (Math.pow(discriminant,.5) - 
    -1*super.getMiddleCoefficent())/(2*super.getLeadCoefficent());
  }
  public int getDiscriminant(){
    return discriminant;
  }

  public boolean isPerfectSquare(){
    if(Math.pow(super.getLastCoefficent(),.5) == super.getLastCoefficent()/2 ||
    Math.pow(super.getLastCoefficent(),.5) == -(super.getLastCoefficent()/2)){
      return true;
    }
    else{
      return false;
    }
  }

  public String toString(){
    return super.toString() + " " + super.getLeadCoefficent() + "x^2 + " +   
    super.getMiddleCoefficent() + "x + " + super.getLastCoefficent();
  }

  public boolean equals(Quadratic other){
    return super.equals(other);
  }
}
