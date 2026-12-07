package androidx.window.embedding;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import androidx.window.b;
import androidx.window.embedding.f0;
import androidx.window.embedding.g;
import androidx.window.embedding.g0;
import androidx.window.embedding.h4;
import androidx.window.embedding.j4;
import androidx.window.embedding.k4;
import androidx.window.embedding.l;
import androidx.window.embedding.z3;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: RuleParser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u00020\b*\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010 J!\u0010&\u001a\u00020%2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b&\u0010'J)\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010*2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010)\u001a\u00020(H\u0000¢\u0006\u0004\b+\u0010,¨\u0006-"}, d2 = {"Landroidx/window/embedding/m1;", "", "<init>", "()V", "Ljava/util/HashSet;", "Landroidx/window/embedding/t0;", "Lkotlin/collections/HashSet;", "rule", "", "a", "(Ljava/util/HashSet;Landroidx/window/embedding/t0;)V", "Landroid/content/Context;", "context", "Landroid/content/res/XmlResourceParser;", "parser", "Landroidx/window/embedding/h4;", "h", "(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)Landroidx/window/embedding/h4;", "Landroidx/window/embedding/j4;", "i", "(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)Landroidx/window/embedding/j4;", "Landroidx/window/embedding/g4;", "g", "(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)Landroidx/window/embedding/g4;", "Landroidx/window/embedding/g;", "d", "(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)Landroidx/window/embedding/g;", "Landroidx/window/embedding/f;", "c", "(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)Landroidx/window/embedding/f;", "Landroidx/window/embedding/l;", "e", "(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)Landroidx/window/embedding/l;", "", "pkg", "", "clsSeq", "Landroid/content/ComponentName;", "b", "(Ljava/lang/String;Ljava/lang/CharSequence;)Landroid/content/ComponentName;", "", "staticRuleResourceId", "", "f", "(Landroid/content/Context;I)Ljava/util/Set;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRuleParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RuleParser.kt\nandroidx/window/embedding/RuleParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,500:1\n1863#2,2:501\n*S KotlinDebug\n*F\n+ 1 RuleParser.kt\nandroidx/window/embedding/RuleParser\n*L\n155#1:501,2\n*E\n"})
public final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final m1 f64580a = new m1();

    private m1() {
    }

    private final void a(HashSet<t0> hashSet, t0 t0Var) {
        String strA = t0Var.a();
        for (t0 t0Var2 : hashSet) {
            if (strA != null && strA.equals(t0Var2.a())) {
                throw new IllegalArgumentException("Duplicated tag: " + strA + " for " + t0Var + ". The tag must be unique in XML rule definition.");
            }
        }
        hashSet.add(t0Var);
    }

    private final ComponentName b(String str, CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            throw new IllegalArgumentException("Activity name must not be null");
        }
        String string = charSequence.toString();
        if (string.charAt(0) == '.') {
            return new ComponentName(str, androidx.camera.core.k.a(str, string));
        }
        int iI3 = StringsKt.I3(string, '/', 0, false, 6, null);
        if (iI3 > 0) {
            str = string.substring(0, iI3);
            Intrinsics.o(str, "substring(...)");
            string = string.substring(iI3 + 1);
            Intrinsics.o(string, "substring(...)");
        }
        String str2 = string;
        if (str2.equals("*") || StringsKt.I3(str2, org.apache.commons.io.j.f116242a, 0, false, 6, null) >= 0) {
            return new ComponentName(str, str2);
        }
        return new ComponentName(str, str + org.apache.commons.io.j.f116242a + str2);
    }

    private final f c(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(xmlResourceParser, b.c.f64247a, 0, 0);
        String string = typedArrayObtainStyledAttributes.getString(b.c.f64249c);
        String string2 = typedArrayObtainStyledAttributes.getString(b.c.f64248b);
        String packageName = context.getApplicationContext().getPackageName();
        Intrinsics.m(packageName);
        return new f(b(packageName, string), string2);
    }

    private final g d(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(xmlResourceParser, b.c.f64250d, 0, 0);
        String string = typedArrayObtainStyledAttributes.getString(b.c.f64252f);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(b.c.f64251e, false);
        typedArrayObtainStyledAttributes.recycle();
        g.a aVar = new g.a(EmptySet.f107857a);
        aVar.b(z10);
        if (string != null) {
            aVar.c(string);
        }
        return aVar.a();
    }

    private final l e(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(xmlResourceParser, b.c.f64253g, 0, 0);
        int i10 = typedArrayObtainStyledAttributes.getInt(b.c.f64257k, 0);
        l.b bVar = l.f64531c;
        bVar.g(i10, typedArrayObtainStyledAttributes.hasValue(b.c.f64255i), typedArrayObtainStyledAttributes.hasValue(b.c.f64254h), typedArrayObtainStyledAttributes.hasValue(b.c.f64259m));
        return bVar.d(i10, typedArrayObtainStyledAttributes.getInt(b.c.f64258l, -1), typedArrayObtainStyledAttributes.getColor(b.c.f64256j, -16777216), typedArrayObtainStyledAttributes.getFloat(b.c.f64255i, -1.0f), typedArrayObtainStyledAttributes.getFloat(b.c.f64254h, -1.0f), typedArrayObtainStyledAttributes.getBoolean(b.c.f64259m, false));
    }

    private final g4 g(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(xmlResourceParser, b.c.f64260n, 0, 0);
        String string = typedArrayObtainStyledAttributes.getString(b.c.f64261o);
        String string2 = typedArrayObtainStyledAttributes.getString(b.c.f64263q);
        String string3 = typedArrayObtainStyledAttributes.getString(b.c.f64262p);
        String packageName = context.getApplicationContext().getPackageName();
        Intrinsics.m(packageName);
        return new g4(b(packageName, string), b(packageName, string2), string3);
    }

    private final h4 h(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(xmlResourceParser, b.c.f64264r, 0, 0);
        String string = typedArrayObtainStyledAttributes.getString(b.c.G);
        float f10 = typedArrayObtainStyledAttributes.getFloat(b.c.F, 0.5f);
        int integer = typedArrayObtainStyledAttributes.getInteger(b.c.D, 600);
        int integer2 = typedArrayObtainStyledAttributes.getInteger(b.c.B, 600);
        int integer3 = typedArrayObtainStyledAttributes.getInteger(b.c.C, 600);
        float f11 = typedArrayObtainStyledAttributes.getFloat(b.c.A, k4.f64515k.b());
        float f12 = typedArrayObtainStyledAttributes.getFloat(b.c.f64272z, k4.f64516l.b());
        int i10 = typedArrayObtainStyledAttributes.getInt(b.c.f64271y, z3.c.f64695d.b());
        int i11 = typedArrayObtainStyledAttributes.getInt(b.c.f64267u, k4.d.f64526d.b());
        int i12 = typedArrayObtainStyledAttributes.getInt(b.c.f64268v, k4.d.f64527e.b());
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(b.c.f64266t, false);
        int color = typedArrayObtainStyledAttributes.getColor(b.c.f64265s, 0);
        int i13 = b.c.E;
        f0.a aVar = f0.a.f64403c;
        int i14 = typedArrayObtainStyledAttributes.getInt(i13, aVar.b());
        int i15 = typedArrayObtainStyledAttributes.getInt(b.c.f64270x, aVar.b());
        int i16 = typedArrayObtainStyledAttributes.getInt(b.c.f64269w, aVar.b());
        typedArrayObtainStyledAttributes.recycle();
        f0.b bVar = new f0.b();
        bVar.b(e0.f64389a.a(color));
        f0.a.C0629a c0629a = f0.a.f64402b;
        bVar.e(c0629a.a(i14));
        bVar.d(c0629a.a(i15));
        bVar.c(c0629a.a(i16));
        f0 f0VarA = bVar.a();
        z3.a aVar2 = new z3.a();
        aVar2.e(z3.d.f64702c.b(f10));
        aVar2.d(z3.c.f64694c.a(i10));
        aVar2.b(f0VarA);
        z3 z3VarA = aVar2.a();
        h4.a aVar3 = new h4.a(EmptySet.f107857a);
        aVar3.k(string);
        aVar3.j(integer);
        aVar3.h(integer2);
        aVar3.i(integer3);
        g0.a aVar4 = g0.f64421c;
        aVar3.g(aVar4.a(f11));
        aVar3.f(aVar4.a(f12));
        k4.d.a aVar5 = k4.d.f64525c;
        aVar3.d(aVar5.a(i11));
        aVar3.e(aVar5.a(i12));
        aVar3.b(z10);
        aVar3.c(z3VarA);
        return aVar3.a();
    }

    private final j4 i(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(xmlResourceParser, b.c.H, 0, 0);
        String string = typedArrayObtainStyledAttributes.getString(b.c.W);
        String string2 = typedArrayObtainStyledAttributes.getString(b.c.K);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(b.c.V, false);
        int i10 = typedArrayObtainStyledAttributes.getInt(b.c.J, k4.d.f64527e.b());
        if (i10 == k4.d.f64526d.b()) {
            throw new IllegalArgumentException("Never is not a valid configuration for Placeholder activities. Please use FINISH_ALWAYS or FINISH_ADJACENT instead or refer to the current API");
        }
        float f10 = typedArrayObtainStyledAttributes.getFloat(b.c.U, 0.5f);
        int integer = typedArrayObtainStyledAttributes.getInteger(b.c.S, 600);
        int integer2 = typedArrayObtainStyledAttributes.getInteger(b.c.Q, 600);
        int integer3 = typedArrayObtainStyledAttributes.getInteger(b.c.R, 600);
        float f11 = typedArrayObtainStyledAttributes.getFloat(b.c.P, k4.f64515k.b());
        float f12 = typedArrayObtainStyledAttributes.getFloat(b.c.O, k4.f64516l.b());
        int i11 = typedArrayObtainStyledAttributes.getInt(b.c.N, z3.c.f64695d.b());
        int color = typedArrayObtainStyledAttributes.getColor(b.c.I, 0);
        int i12 = b.c.T;
        f0.a aVar = f0.a.f64403c;
        int i13 = typedArrayObtainStyledAttributes.getInt(i12, aVar.b());
        int i14 = typedArrayObtainStyledAttributes.getInt(b.c.M, aVar.b());
        int i15 = typedArrayObtainStyledAttributes.getInt(b.c.L, aVar.b());
        typedArrayObtainStyledAttributes.recycle();
        f0.b bVar = new f0.b();
        bVar.b(e0.f64389a.a(color));
        f0.a.C0629a c0629a = f0.a.f64402b;
        bVar.e(c0629a.a(i13));
        bVar.d(c0629a.a(i14));
        bVar.c(c0629a.a(i15));
        f0 f0VarA = bVar.a();
        z3.a aVar2 = new z3.a();
        aVar2.e(z3.d.f64702c.b(f10));
        aVar2.d(z3.c.f64694c.a(i11));
        aVar2.b(f0VarA);
        z3 z3VarA = aVar2.a();
        String packageName = context.getApplicationContext().getPackageName();
        m1 m1Var = f64580a;
        Intrinsics.m(packageName);
        ComponentName componentNameB = m1Var.b(packageName, string2);
        EmptySet emptySet = EmptySet.f107857a;
        Intent component = new Intent().setComponent(componentNameB);
        Intrinsics.o(component, "setComponent(...)");
        j4.a aVar3 = new j4.a(emptySet, component);
        aVar3.j(string);
        aVar3.h(integer);
        aVar3.f(integer2);
        aVar3.g(integer3);
        g0.a aVar4 = g0.f64421c;
        aVar3.e(aVar4.a(f11));
        aVar3.d(aVar4.a(f12));
        aVar3.i(z10);
        aVar3.c(k4.d.f64525c.a(i10));
        aVar3.b(z3VarA);
        return aVar3.a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @qd.m
    public final Set<t0> f(@qd.l Context context, @androidx.annotation.o1 int i10) throws XmlPullParserException, IOException {
        j4 j4VarA;
        h4 h4VarA;
        g gVarD;
        Intrinsics.p(context, "context");
        try {
            XmlResourceParser xml = context.getResources().getXml(i10);
            Intrinsics.o(xml, "getXml(...)");
            HashSet<t0> hashSet = new HashSet<>();
            int depth = xml.getDepth();
            int next = xml.next();
            h4 h4Var = null;
            g gVar = null;
            j4 j4Var = null;
            while (next != 1 && (next != 3 || xml.getDepth() > depth)) {
                if (xml.getEventType() != 2 || "split-config".equals(xml.getName())) {
                    next = xml.next();
                } else {
                    String name = xml.getName();
                    if (name != null) {
                        switch (name.hashCode()) {
                            case 304713008:
                                if (name.equals("DividerAttributes")) {
                                    if (h4Var == null && j4Var == null) {
                                        throw new IllegalArgumentException("Found orphaned DividerAttributes");
                                    }
                                    l lVarE = e(context, xml);
                                    if (h4Var != null) {
                                        hashSet.remove(h4Var);
                                        z3.a aVar = new z3.a(h4Var.e());
                                        aVar.c(lVarE);
                                        z3 z3VarA = aVar.a();
                                        h4.a aVar2 = new h4.a(h4Var);
                                        aVar2.c(z3VarA);
                                        h4VarA = aVar2.a();
                                        a(hashSet, h4VarA);
                                        h4Var = h4VarA;
                                    } else if (j4Var != null) {
                                        hashSet.remove(j4Var);
                                        z3.a aVar3 = new z3.a(j4Var.e());
                                        aVar3.c(lVarE);
                                        z3 z3VarA2 = aVar3.a();
                                        j4.a aVar4 = new j4.a(j4Var);
                                        aVar4.b(z3VarA2);
                                        j4VarA = aVar4.a();
                                        a(hashSet, j4VarA);
                                        j4Var = j4VarA;
                                    }
                                }
                                break;
                            case 511422343:
                                if (name.equals("ActivityFilter")) {
                                    if (gVar == null && j4Var == null) {
                                        throw new IllegalArgumentException("Found orphaned ActivityFilter");
                                    }
                                    f fVarC = c(context, xml);
                                    if (gVar != null) {
                                        hashSet.remove(gVar);
                                        gVarD = gVar.d(fVarC);
                                        a(hashSet, gVarD);
                                        gVar = gVarD;
                                    } else if (j4Var != null) {
                                        hashSet.remove(j4Var);
                                        j4VarA = j4Var.o(fVarC);
                                        a(hashSet, j4VarA);
                                        j4Var = j4VarA;
                                    }
                                }
                                break;
                            case 520447504:
                                if (name.equals("SplitPairRule")) {
                                    h4VarA = h(context, xml);
                                    a(hashSet, h4VarA);
                                    gVar = null;
                                    j4Var = null;
                                    h4Var = h4VarA;
                                }
                                break;
                            case 1579230604:
                                if (name.equals("SplitPairFilter")) {
                                    if (h4Var == null) {
                                        throw new IllegalArgumentException("Found orphaned SplitPairFilter outside of SplitPairRule");
                                    }
                                    g4 g4VarG = g(context, xml);
                                    hashSet.remove(h4Var);
                                    h4VarA = h4Var.o(g4VarG);
                                    a(hashSet, h4VarA);
                                    h4Var = h4VarA;
                                }
                                break;
                            case 1793077963:
                                if (name.equals("ActivityRule")) {
                                    gVarD = d(context, xml);
                                    a(hashSet, gVarD);
                                    h4Var = null;
                                    j4Var = null;
                                    gVar = gVarD;
                                }
                                break;
                            case 2050988213:
                                if (name.equals("SplitPlaceholderRule")) {
                                    j4VarA = i(context, xml);
                                    a(hashSet, j4VarA);
                                    h4Var = null;
                                    gVar = null;
                                    j4Var = j4VarA;
                                }
                                break;
                        }
                    }
                    next = xml.next();
                }
            }
            return hashSet;
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }
}