class ObjectsAsParams {

  interface ToyObjectes {
    void o();
  }

  public void main(String[] args) {
    Obj o = new Obj();
    ObjToPassed oo = new ObjToPassed();
    o.runner(oo);
    o.o();
  }

  class Obj {
    private ObjToPassed sotoredO;

    void runner(ObjToPassed o) {
      this.sotoredO = o;
      // its pointing to the same memory
      ObjToPassed.InnerObject I = o.new InnerObject();
      I.increment();
    }

    void o() {
      this.sotoredO.o();
    }
  }

  class ObjToPassed {
    protected int a = 21;

    class InnerObject {
      void increment() {
        a = a + 1;
      }
    }

    void o() {
      System.out.print(a);
    }
  }
}
