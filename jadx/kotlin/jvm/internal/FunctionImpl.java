package kotlin.jvm.internal;

import androidx.camera.camera2.internal.o3;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Function;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function12;
import kotlin.jvm.functions.Function13;
import kotlin.jvm.functions.Function14;
import kotlin.jvm.functions.Function15;
import kotlin.jvm.functions.Function16;
import kotlin.jvm.functions.Function17;
import kotlin.jvm.functions.Function18;
import kotlin.jvm.functions.Function19;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function20;
import kotlin.jvm.functions.Function21;
import kotlin.jvm.functions.Function22;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.functions.Function9;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated(level = DeprecationLevel.ERROR, message = "This class is no longer supported, do not use it.")
@Deprecated
public abstract class FunctionImpl implements Function, Serializable, Function0, Function1, Function2, Function3, Function4, Function5, Function6, Function7, Function8, Function9, Function10, Function11, Function12, Function13, Function14, Function15, Function16, Function17, Function18, Function19, Function20, Function21, Function22 {
    private void d(int i10) {
        if (getArity() == i10) {
            return;
        }
        h(i10);
        throw null;
    }

    private void h(int i10) {
        StringBuilder sbA = o3.a("Wrong function arity, expected: ", i10, ", actual: ");
        sbA.append(getArity());
        throw new IllegalStateException(sbA.toString());
    }

    @Override // kotlin.jvm.functions.Function4
    public Object H(Object obj, Object obj2, Object obj3, Object obj4) {
        d(4);
        e(obj, obj2, obj3, obj4);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function8
    public Object I(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        d(8);
        e(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function22
    public Object J(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18, Object obj19, Object obj20, Object obj21, Object obj22) {
        d(22);
        e(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, obj19, obj20, obj21, obj22);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function6
    public Object K(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        d(6);
        e(obj, obj2, obj3, obj4, obj5, obj6);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function14
    public Object L(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14) {
        d(14);
        e(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function17
    public Object N(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17) {
        d(17);
        e(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function7
    public Object P(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        d(7);
        e(obj, obj2, obj3, obj4, obj5, obj6, obj7);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function15
    public Object Q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15) {
        d(15);
        e(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function18
    public Object R(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18) {
        d(18);
        e(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function9
    public Object X(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9) {
        d(9);
        e(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function10
    public Object Z(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        d(10);
        e(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10);
        throw null;
    }

    public Object e(Object... objArr) {
        throw new UnsupportedOperationException();
    }

    @Override // kotlin.jvm.functions.Function11
    public Object f(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11) {
        d(11);
        e(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11);
        throw null;
    }

    public abstract int getArity();

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        d(0);
        e(new Object[0]);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function20
    public Object k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18, Object obj19, Object obj20) {
        d(20);
        e(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, obj19, obj20);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function13
    public Object m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13) {
        d(13);
        e(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function3
    public Object r(Object obj, Object obj2, Object obj3) {
        d(3);
        e(obj, obj2, obj3);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function12
    public Object s(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12) {
        d(12);
        e(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function19
    public Object t(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18, Object obj19) {
        d(19);
        e(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, obj19);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function16
    public Object u(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16) {
        d(16);
        e(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function5
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        d(5);
        e(obj, obj2, obj3, obj4, obj5);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function21
    public Object x(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18, Object obj19, Object obj20, Object obj21) {
        d(21);
        e(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, obj19, obj20, obj21);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        d(1);
        e(obj);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public Object invoke(Object obj, Object obj2) {
        d(2);
        e(obj, obj2);
        throw null;
    }
}