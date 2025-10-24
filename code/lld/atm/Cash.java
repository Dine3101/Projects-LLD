package code.lld.atm;

public enum Cash{
  HundredRupee(100,1),FiveHundredRupee(500,2),ThousandRupee(1000,3);
  private final int value;
  private final int id;
  private Cash(int value,int id){
    this.value=value;
    this.id=id;
  }
  public int getValue(){
    return this.value;
  }

  public int getId(){
    return this.id;
  }

  public static Cash value(int value){
    switch(value){
      case 100:return HundredRupee;
      case 500:return FiveHundredRupee;
      case 1000:return ThousandRupee;
      default:return null;
    }
  }

  public static Cash id(int id){
    switch(id){
      case 1:return HundredRupee;
      case 2:return FiveHundredRupee;
      case 3:return ThousandRupee;
      default:return null;
    }
  }

  @Override
  public String toString(){
    return this.getId()+"."+this.name();
  }

}
