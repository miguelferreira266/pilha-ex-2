package pilha;

public class PilhaInt {
    private static class No { int valor; No prox; No(int v, No p){ valor=v; prox=p; } }
    private No topo; private int tamanho;
    public void push(int v){ topo = new No(v, topo); tamanho++; }
    public int pop(){ if(isEmpty()) throw new IllegalStateException("Pilha vazia"); int v=topo.valor; topo=topo.prox; tamanho--; return v; }
    public int top(){ if(isEmpty()) throw new IllegalStateException("Pilha vazia"); return topo.valor; }
    public boolean isEmpty(){ return tamanho==0; }
    public int size(){ return tamanho; }
    public void clear(){ topo=null; tamanho=0; }
    public int max(){ if(isEmpty()) throw new IllegalStateException("Pilha vazia"); int m=Integer.MIN_VALUE; for(No n=topo;n!=null;n=n.prox) if(n.valor>m) m=n.valor; return m; }
    @Override public String toString(){ StringBuilder sb=new StringBuilder("[topo -> "); for(No n=topo;n!=null;n=n.prox){ sb.append(n.valor); if(n.prox!=null) sb.append(", "); } return sb.append("]").toString(); }
}