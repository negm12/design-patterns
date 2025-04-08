public class Builder {

//    this is creation dp that provide object creation that have optional params

    private String name;
    private int age ;

    private Builder(UserBuilder user){
        this.name = user.name;
        this.age = user.age;
    }

    public static class UserBuilder{
        private String name;
        private int age ;

//        this constructor used for required params
       public UserBuilder(String name){
            this.name = name;
        }


//        setter used for optional params
        public UserBuilder setAge(int age){
           this.age = age;
           return this;
        }

//        return the bulder object with optional params if age == null it will be set in the bulder with null also
        public Builder build(){
           return new Builder(this);
        }
    }

    @Override
    public String toString() {
        return "Builder{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
