package androidx.camera.core.streamsharing;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.impl.s3;
import androidx.camera.core.m0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: DynamicRangeUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private a() {
    }

    @q0
    private static m0 a(@o0 List<m0> list) {
        if (list.isEmpty()) {
            return null;
        }
        m0 m0Var = list.get(0);
        Integer numValueOf = Integer.valueOf(m0Var.b());
        Integer numValueOf2 = Integer.valueOf(m0Var.a());
        for (int i10 = 1; i10 < list.size(); i10++) {
            m0 m0Var2 = list.get(i10);
            numValueOf = c(numValueOf, Integer.valueOf(m0Var2.b()));
            numValueOf2 = b(numValueOf2, Integer.valueOf(m0Var2.a()));
            if (numValueOf == null || numValueOf2 == null) {
                return null;
            }
        }
        return new m0(numValueOf.intValue(), numValueOf2.intValue());
    }

    @q0
    private static Integer b(@o0 Integer num, @o0 Integer num2) {
        if (num.equals(0)) {
            return num2;
        }
        if (num2.equals(0) || num.equals(num2)) {
            return num;
        }
        return null;
    }

    @q0
    private static Integer c(@o0 Integer num, @o0 Integer num2) {
        if (num.equals(0)) {
            return num2;
        }
        if (!num2.equals(0)) {
            if (num.equals(2) && !num2.equals(1)) {
                return num2;
            }
            if ((!num2.equals(2) || num.equals(1)) && !num.equals(num2)) {
                return null;
            }
        }
        return num;
    }

    @q0
    public static m0 d(@o0 Set<s3<?>> set) {
        ArrayList arrayList = new ArrayList();
        Iterator<s3<?>> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().B());
        }
        return a(arrayList);
    }
}