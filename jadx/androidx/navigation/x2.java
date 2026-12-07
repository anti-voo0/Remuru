package androidx.navigation;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.annotation.c1;
import androidx.navigation.b4;
import androidx.navigation.k0;
import androidx.navigation.q1;
import androidx.navigation.y2;
import d3.a;
import java.io.IOException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: NavInflater.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \"2\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J3\u0010\u001a\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\n\u0010\u0019\u001a\u00060\u0017j\u0002`\u00182\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010!J7\u0010\"\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u00020$2\b\b\u0001\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010(¨\u0006)"}, d2 = {"Landroidx/navigation/x2;", "", "Landroid/content/Context;", "context", "Landroidx/navigation/u3;", "navigatorProvider", "<init>", "(Landroid/content/Context;Landroidx/navigation/u3;)V", "Landroid/content/res/Resources;", "res", "Landroid/content/res/XmlResourceParser;", "parser", "Landroid/util/AttributeSet;", "attrs", "", "graphResId", "Landroidx/navigation/a2;", "a", "(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;Landroid/util/AttributeSet;I)Landroidx/navigation/a2;", "dest", "", "f", "(Landroid/content/res/Resources;Landroidx/navigation/a2;Landroid/util/AttributeSet;I)V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "savedState", "e", "(Landroid/content/res/Resources;Landroid/os/Bundle;Landroid/util/AttributeSet;I)V", "Landroid/content/res/TypedArray;", "Landroidx/navigation/k0;", "d", "(Landroid/content/res/TypedArray;Landroid/content/res/Resources;I)Landroidx/navigation/k0;", "g", "(Landroid/content/res/Resources;Landroidx/navigation/a2;Landroid/util/AttributeSet;)V", "c", "(Landroid/content/res/Resources;Landroidx/navigation/a2;Landroid/util/AttributeSet;Landroid/content/res/XmlResourceParser;I)V", "Landroidx/navigation/g2;", "b", "(I)Landroidx/navigation/g2;", "Landroid/content/Context;", "Landroidx/navigation/u3;", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavInflater.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavInflater.android.kt\nandroidx/navigation/NavInflater\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 TypedArray.kt\nandroidx/core/content/res/TypedArrayKt\n+ 4 Context.kt\nandroidx/core/content/ContextKt\n+ 5 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 7 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 8 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 9 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,367:1\n1#2:368\n1#2:408\n233#3,3:369\n233#3,3:372\n233#3,3:375\n233#3,3:378\n52#4,8:381\n60#4:412\n27#5:389\n46#5:390\n32#5,4:391\n31#5,7:401\n126#6:395\n153#6,3:396\n37#7,2:399\n106#8:409\n90#8:411\n46#9:410\n*S KotlinDebug\n*F\n+ 1 NavInflater.android.kt\nandroidx/navigation/NavInflater\n*L\n314#1:408\n112#1:369,3\n130#1:372,3\n146#1:375,3\n263#1:378,3\n297#1:381,8\n297#1:412\n314#1:389\n314#1:390\n314#1:391,4\n314#1:401,7\n314#1:395\n314#1:396,3\n314#1:399,2\n314#1:409\n334#1:411\n314#1:410\n*E\n"})
public final class x2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Context f59389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final u3 f59390b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final String f59383d = "argument";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final String f59384e = "deepLink";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final String f59385f = "action";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final String f59386g = "include";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final String f59387h = "${applicationId}";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f59382c = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final ThreadLocal<TypedValue> f59388i = new ThreadLocal<>();

    /* JADX INFO: compiled from: NavInflater.android.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\t8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/navigation/x2$a;", "", "<init>", "()V", "Landroid/util/TypedValue;", "value", "Landroidx/navigation/g3;", "navType", "expectedNavType", "", "argType", "foundType", "a", "(Landroid/util/TypedValue;Landroidx/navigation/g3;Landroidx/navigation/g3;Ljava/lang/String;Ljava/lang/String;)Landroidx/navigation/g3;", "TAG_ARGUMENT", "Ljava/lang/String;", "TAG_DEEP_LINK", "TAG_ACTION", "TAG_INCLUDE", "APPLICATION_ID_PLACEHOLDER", "Ljava/lang/ThreadLocal;", "sTmpValue", "Ljava/lang/ThreadLocal;", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final g3<?> a(@qd.l TypedValue value, @qd.m g3<?> g3Var, @qd.l g3<?> expectedNavType, @qd.m String str, @qd.l String foundType) throws XmlPullParserException {
            Intrinsics.p(value, "value");
            Intrinsics.p(expectedNavType, "expectedNavType");
            Intrinsics.p(foundType, "foundType");
            if (g3Var == null || g3Var == expectedNavType) {
                return g3Var == null ? expectedNavType : g3Var;
            }
            StringBuilder sbA = androidx.constraintlayout.core.parser.b.a("Type is ", str, " but found ", foundType, ": ");
            sbA.append(value.data);
            throw new XmlPullParserException(sbA.toString());
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public x2(@qd.l Context context, @qd.l u3 navigatorProvider) {
        Intrinsics.p(context, "context");
        Intrinsics.p(navigatorProvider, "navigatorProvider");
        this.f59389a = context;
        this.f59390b = navigatorProvider;
    }

    private final a2 a(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, int i10) throws XmlPullParserException, IOException {
        int depth;
        u3 u3Var = this.f59390b;
        String name = xmlResourceParser.getName();
        Intrinsics.o(name, "getName(...)");
        a2 a2VarC = u3Var.f(name).c();
        a2VarC.e0(this.f59389a, attributeSet);
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2) {
                String name2 = xmlResourceParser.getName();
                if ("argument".equals(name2)) {
                    f(resources, a2VarC, attributeSet, i10);
                } else if ("deepLink".equals(name2)) {
                    g(resources, a2VarC, attributeSet);
                } else if ("action".equals(name2)) {
                    c(resources, a2VarC, attributeSet, xmlResourceParser, i10);
                } else {
                    Resources resources2 = resources;
                    XmlResourceParser xmlResourceParser2 = xmlResourceParser;
                    AttributeSet attributeSet2 = attributeSet;
                    int i11 = i10;
                    if ("include".equals(name2) && (a2VarC instanceof g2)) {
                        TypedArray typedArrayObtainAttributes = resources2.obtainAttributes(attributeSet2, b4.c.f58678i);
                        Intrinsics.o(typedArrayObtainAttributes, "obtainAttributes(...)");
                        ((g2) a2VarC).w0(b(typedArrayObtainAttributes.getResourceId(b4.c.f58679j, 0)));
                        Unit unit = Unit.f107790a;
                        typedArrayObtainAttributes.recycle();
                    } else if (a2VarC instanceof g2) {
                        ((g2) a2VarC).w0(a(resources2, xmlResourceParser2, attributeSet2, i11));
                    }
                    resources = resources2;
                    attributeSet = attributeSet2;
                    xmlResourceParser = xmlResourceParser2;
                    i10 = i11;
                }
            }
        }
        return a2VarC;
    }

    private final void c(Resources resources, a2 a2Var, AttributeSet attributeSet, XmlResourceParser xmlResourceParser, int i10) throws XmlPullParserException, IOException {
        int depth;
        Context context = this.f59389a;
        int[] NavAction = a.b.f96388a;
        Intrinsics.o(NavAction, "NavAction");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, NavAction, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(a.b.f96389b, 0);
        f0 f0Var = new f0(typedArrayObtainStyledAttributes.getResourceId(a.b.f96390c, 0), null, null, 6, null);
        y2.a aVar = new y2.a();
        aVar.d(typedArrayObtainStyledAttributes.getBoolean(a.b.f96393f, false));
        aVar.v(typedArrayObtainStyledAttributes.getBoolean(a.b.f96399l, false));
        aVar.h(typedArrayObtainStyledAttributes.getResourceId(a.b.f96396i, -1), typedArrayObtainStyledAttributes.getBoolean(a.b.f96397j, false), typedArrayObtainStyledAttributes.getBoolean(a.b.f96398k, false));
        aVar.b(typedArrayObtainStyledAttributes.getResourceId(a.b.f96391d, -1));
        aVar.c(typedArrayObtainStyledAttributes.getResourceId(a.b.f96392e, -1));
        aVar.e(typedArrayObtainStyledAttributes.getResourceId(a.b.f96394g, -1));
        aVar.f(typedArrayObtainStyledAttributes.getResourceId(a.b.f96395h, -1));
        f0Var.e(aVar.a());
        MapsKt.z();
        Pair[] pairArr = new Pair[0];
        Bundle bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && "argument".equals(xmlResourceParser.getName())) {
                e(resources, bundleB, attributeSet, i10);
            }
        }
        if (!bundleB.isEmpty()) {
            f0Var.d(bundleB);
        }
        a2Var.l0(resourceId, f0Var);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final k0 d(TypedArray typedArray, Resources resources, int i10) throws XmlPullParserException {
        int iValueOf;
        k0.a aVar = new k0.a();
        aVar.c(typedArray.getBoolean(a.b.f96404q, false));
        ThreadLocal<TypedValue> threadLocal = f59388i;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        TypedValue typedValue2 = typedValue;
        String string = typedArray.getString(a.b.f96403p);
        Object objO = null;
        g3 g3VarA = string != null ? g3.f59069c.a(string, resources.getResourcePackageName(i10)) : null;
        if (typedArray.getValue(a.b.f96402o, typedValue2)) {
            g3 g3Var = g3.f59071e;
            if (g3VarA == g3Var) {
                int i11 = typedValue2.resourceId;
                if (i11 != 0) {
                    iValueOf = Integer.valueOf(i11);
                } else {
                    if (typedValue2.type != 16 || typedValue2.data != 0) {
                        throw new XmlPullParserException("unsupported value '" + ((Object) typedValue2.string) + "' for " + g3VarA.c() + ". Must be a reference to a resource.");
                    }
                    iValueOf = 0;
                }
                objO = iValueOf;
            } else {
                int i12 = typedValue2.resourceId;
                if (i12 != 0) {
                    if (g3VarA != null) {
                        throw new XmlPullParserException("unsupported value '" + ((Object) typedValue2.string) + "' for " + g3VarA.c() + ". You must use a \"" + g3Var.c() + "\" type to reference other resources.");
                    }
                    objO = Integer.valueOf(i12);
                    g3VarA = g3Var;
                } else if (g3VarA == g3.f59083q) {
                    objO = typedArray.getString(a.b.f96402o);
                } else {
                    int i13 = typedValue2.type;
                    if (i13 == 3) {
                        String string2 = typedValue2.string.toString();
                        if (g3VarA == null) {
                            g3VarA = g3.f59069c.b(string2);
                        }
                        objO = g3VarA.o(string2);
                    } else if (i13 == 4) {
                        g3VarA = f59382c.a(typedValue2, g3VarA, g3.f59077k, string, "float");
                        objO = Float.valueOf(typedValue2.getFloat());
                    } else if (i13 == 5) {
                        g3VarA = f59382c.a(typedValue2, g3VarA, g3.f59070d, string, "dimension");
                        objO = Integer.valueOf((int) typedValue2.getDimension(resources.getDisplayMetrics()));
                    } else if (i13 == 18) {
                        g3VarA = f59382c.a(typedValue2, g3VarA, g3.f59080n, string, "boolean");
                        objO = Boolean.valueOf(typedValue2.data != 0);
                    } else {
                        if (i13 < 16 || i13 > 31) {
                            throw new XmlPullParserException("unsupported argument type " + typedValue2.type);
                        }
                        g3 g3Var2 = g3.f59077k;
                        if (g3VarA == g3Var2) {
                            g3VarA = f59382c.a(typedValue2, g3VarA, g3Var2, string, "float");
                            objO = Float.valueOf(typedValue2.data);
                        } else {
                            g3VarA = f59382c.a(typedValue2, g3VarA, g3.f59070d, string, "integer");
                            objO = Integer.valueOf(typedValue2.data);
                        }
                    }
                }
            }
        }
        if (objO != null) {
            aVar.b(objO);
        }
        if (g3VarA != null) {
            aVar.d(g3VarA);
        }
        return aVar.a();
    }

    private final void e(Resources resources, Bundle bundle, AttributeSet attributeSet, int i10) throws XmlPullParserException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, a.b.f96400m);
        Intrinsics.o(typedArrayObtainAttributes, "obtainAttributes(...)");
        String string = typedArrayObtainAttributes.getString(a.b.f96401n);
        if (string == null) {
            throw new XmlPullParserException("Arguments must have a name");
        }
        k0 k0VarD = d(typedArrayObtainAttributes, resources, i10);
        if (k0VarD.c()) {
            k0VarD.f(string, bundle);
        }
        Unit unit = Unit.f107790a;
        typedArrayObtainAttributes.recycle();
    }

    private final void f(Resources resources, a2 a2Var, AttributeSet attributeSet, int i10) throws XmlPullParserException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, a.b.f96400m);
        Intrinsics.o(typedArrayObtainAttributes, "obtainAttributes(...)");
        String string = typedArrayObtainAttributes.getString(a.b.f96401n);
        if (string == null) {
            throw new XmlPullParserException("Arguments must have a name");
        }
        a2Var.c(string, d(typedArrayObtainAttributes, resources, i10));
        Unit unit = Unit.f107790a;
        typedArrayObtainAttributes.recycle();
    }

    private final void g(Resources resources, a2 a2Var, AttributeSet attributeSet) throws XmlPullParserException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, a.b.f96405r);
        Intrinsics.o(typedArrayObtainAttributes, "obtainAttributes(...)");
        String string = typedArrayObtainAttributes.getString(a.b.f96409v);
        String string2 = typedArrayObtainAttributes.getString(a.b.f96407t);
        String string3 = typedArrayObtainAttributes.getString(a.b.f96408u);
        if ((string == null || string.length() == 0) && ((string2 == null || string2.length() == 0) && (string3 == null || string3.length() == 0))) {
            throw new XmlPullParserException("Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType");
        }
        q1.a aVar = new q1.a();
        if (string != null) {
            String packageName = this.f59389a.getPackageName();
            Intrinsics.o(packageName, "getPackageName(...)");
            aVar.g(StringsKt.z2(string, "${applicationId}", packageName, false, 4, null));
        }
        if (string2 != null && string2.length() != 0) {
            String packageName2 = this.f59389a.getPackageName();
            Intrinsics.o(packageName2, "getPackageName(...)");
            aVar.e(StringsKt.z2(string2, "${applicationId}", packageName2, false, 4, null));
        }
        if (string3 != null) {
            String packageName3 = this.f59389a.getPackageName();
            Intrinsics.o(packageName3, "getPackageName(...)");
            aVar.f(StringsKt.z2(string3, "${applicationId}", packageName3, false, 4, null));
        }
        a2Var.e(aVar.a());
        Unit unit = Unit.f107790a;
        typedArrayObtainAttributes.recycle();
    }

    @qd.l
    @SuppressLint({"ResourceType"})
    public final g2 b(@androidx.annotation.n0 int i10) {
        int next;
        Resources resources = this.f59389a.getResources();
        XmlResourceParser xml = resources.getXml(i10);
        Intrinsics.o(xml, "getXml(...)");
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            try {
                try {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } catch (Exception e10) {
                    throw new RuntimeException("Exception inflating " + resources.getResourceName(i10) + " line " + xml.getLineNumber(), e10);
                }
            } finally {
                xml.close();
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        Intrinsics.m(attributeSetAsAttributeSet);
        a2 a2VarA = a(resources, xml, attributeSetAsAttributeSet, i10);
        if (a2VarA instanceof g2) {
            return (g2) a2VarA;
        }
        throw new IllegalArgumentException(("Root element <" + name + "> did not inflate into a NavGraph").toString());
    }
}