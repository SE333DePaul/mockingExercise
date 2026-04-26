package org.example.PorterAdapter;

public class PorterAdapt{
    public static void main (String [] args){
    }
}

class client{
    DB db;
    client(DB db){
        this.db = db;
    }

}

class DAO implements DB{
    @Override
    public void getter() {

    }
}

class DAO2 implements DB{
    @Override
    public void getter() {

    }
}

interface DB{
    public void getter();
}

