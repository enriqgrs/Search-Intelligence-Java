package aima.core.environment.canibales;

import aima.core.agent.Action;
import aima.core.agent.impl.DynamicAction;

public class canibalesBoard {

    public static final Action MOVER_2M   = new DynamicAction("M2M");
    public static final Action MOVER_2C   = new DynamicAction("M2C");
    public static final Action MOVER_1M1C = new DynamicAction("M1M1C");
    public static final Action MOVER_1M   = new DynamicAction("M1M");
    public static final Action MOVER_1C   = new DynamicAction("M1C");

    private int[] state;

    public canibalesBoard() {
        state = new int[] { 3, 3, 0, 0, 0 };
    }

    public canibalesBoard(int[] state) {
        this.state = new int[state.length];
        System.arraycopy(state, 0, this.state, 0, state.length);
    }

    public canibalesBoard(canibalesBoard copyBoard) {
        this(copyBoard.getState());
    }

    public int[] getState() {
        return state;
    }

    /** ¿Aplicable? (respeta reglas) */
    public boolean canMove(Action a) {
        int mI=state[0], cI=state[1], mD=state[2], cD=state[3], b=state[4];
        if (b==0) {
            if (MOVER_2M.equals(a))   return valido(mI-2,cI,mD+2,cD);
            if (MOVER_2C.equals(a))   return valido(mI,cI-2,mD,cD+2);
            if (MOVER_1M1C.equals(a)) return valido(mI-1,cI-1,mD+1,cD+1);
            if (MOVER_1M.equals(a))   return valido(mI-1,cI,mD+1,cD);
            if (MOVER_1C.equals(a))   return valido(mI,cI-1,mD,cD+1);
        } else { 
            if (MOVER_2M.equals(a))   return valido(mI+2,cI,mD-2,cD);
            if (MOVER_2C.equals(a))   return valido(mI,cI+2,mD,cD-2);
            if (MOVER_1M1C.equals(a)) return valido(mI+1,cI+1,mD-1,cD-1);
            if (MOVER_1M.equals(a))   return valido(mI+1,cI,mD-1,cD);
            if (MOVER_1C.equals(a))   return valido(mI,cI+1,mD,cD-1);
        }
        return false;
    }

    public canibalesBoard move(Action a) {
        if (!canMove(a)) return this;
        int mI=state[0], cI=state[1], mD=state[2], cD=state[3], b=state[4];
        if (b==0) {
            if (MOVER_2M.equals(a))         { mI-=2;mD+=2; }
            else if (MOVER_2C.equals(a))    { cI-=2;cD+=2; }
            else if (MOVER_1M1C.equals(a))  { mI--;cI--;mD++;cD++; }
            else if (MOVER_1M.equals(a))    { mI--;mD++; }
            else if (MOVER_1C.equals(a))    { cI--;cD++; }
            b=1;
        } else {
            if (MOVER_2M.equals(a))         { mI+=2;mD-=2; }
            else if (MOVER_2C.equals(a))    { cI+=2;cD-=2; }
            else if (MOVER_1M1C.equals(a))  { mI++;cI++;mD--;cD--; }
            else if (MOVER_1M.equals(a))    { mI++;mD--; }
            else if (MOVER_1C.equals(a))    { cI++;cD--; }
            b=0;
        }
        state[0]=mI; state[1]=cI; state[2]=mD; state[3]=cD; state[4]=b;
        return this;
    }

    private boolean valido(int mI,int cI,int mD,int cD){
        if (mI<0||cI<0||mD<0||cD<0) return false;
        if (mI+mD!=3 || cI+cD!=3)   return false;
        if (mI>0 && cI>mI)          return false;
        if (mD>0 && cD>mD)          return false;
        return true;
    }

    @Override
    public boolean equals(Object o) {
        if (this==o) return true;
        if (o==null || getClass()!=o.getClass()) return false;
        canibalesBoard other=(canibalesBoard)o;
        for (int i=0;i<state.length;i++)
            if (state[i]!=other.state[i]) return false;
        return true;
    }

    @Override
    public int hashCode() {
        int r=17; for (int v: state) r=37*r+v; return r;
    }

    /** Por si lo imprimes sin formateador; el demo usa su propio formato por columnas. */
    @Override
    public String toString() {
        int mI=state[0], cI=state[1], mD=state[2], cD=state[3], b=state[4];
        StringBuilder sb = new StringBuilder();
        sb.append("RIBERA-IZQ ");
        for (int i=0;i<mI;i++) sb.append("M ");
        for (int i=0;i<cI;i++) sb.append("C ");
        if (b==0) sb.append("BOTE ");
        sb.append("--RIO-- ");
        if (b==1) sb.append("BOTE ");
        for (int i=0;i<mD;i++) sb.append("M ");
        for (int i=0;i<cD;i++) sb.append("C ");
        sb.append("RIBERA-DCH");
        return sb.toString().replaceAll("\\s+"," ").trim();
    }
}

