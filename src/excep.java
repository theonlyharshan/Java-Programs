class invalidageException extends Exception{
    invalidageException(String message){
        super(message);
    }
}

class Example{
    public void exam(int a) throws invalidageException{
        if(a<18){
            throw new invalidageException("age must be 18 or greater than 18//!");
        }

    }
    public static void main(String[] args){

        

        try{
            Example em=new Example();
            em.exam(15);
        }
        catch (invalidageException e){
            System.out.println(e.getMessage());
        }
            
    }
}