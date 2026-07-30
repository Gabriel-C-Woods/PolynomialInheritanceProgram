public class Polynomial{
  
  private int degree;
  private int numberOfTerms;

  public Polynomial(int degree, int numberOfTerms){
    if(degree < 0){
      this.degree = 0;
    }
    else
      this.degree = degree;
    this.numberOfTerms = numberOfTerms;
  }

  public int getDegree(){
    return degree;
  }
  public int getNumberOfTerms(){
    return numberOfTerms;
  }

  public String toString(){
    return "Degree: " + degree + " Number of Terms: " + numberOfTerms;
  }

  public boolean equals(Polynomial other){ 
    if(degree == other.getDegree() && numberOfTerms == other.getNumberOfTerms()){
      return true;
    }
    else{
      return false;
    }
  }
}
