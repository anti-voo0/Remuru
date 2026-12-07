package p9;

import com.sand.common.Jsonable;

/* JADX INFO: compiled from: AbstractEvent.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class a extends Jsonable {
    public abstract String name();

    public String toMsgCenterString(String type) {
        o oVar = new o();
        oVar.event = name();
        oVar.data = this;
        oVar.type = type;
        return oVar.toString();
    }

    public String toString() {
        j jVar = new j();
        jVar.event = name();
        jVar.data = this;
        return jVar.toString();
    }
}