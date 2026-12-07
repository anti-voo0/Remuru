package androidx.compose.material;

import androidx.compose.material.ii;
import androidx.compose.ui.g0;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SecureTextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001añ\u0001\u0010 \u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\u0015\b\u0002\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\u0015\b\u0002\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\b\b\u0002\u0010\u000f\u001a\u00020\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0007¢\u0006\u0004\b \u0010!\u001añ\u0001\u0010\"\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\u0015\b\u0002\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\u0015\b\u0002\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\b\b\u0002\u0010\u000f\u001a\u00020\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0007¢\u0006\u0004\b\"\u0010!\"\u0014\u0010%\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$\"\u0014\u0010(\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Landroidx/compose/foundation/text/input/q;", "state", "Landroidx/compose/ui/g0;", "modifier", "", "enabled", "Landroidx/compose/ui/text/v4;", "textStyle", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "label", "placeholder", "leadingIcon", "trailingIcon", "isError", "Landroidx/compose/foundation/text/input/c;", "inputTransformation", "Landroidx/compose/foundation/text/input/u;", "textObfuscationMode", "", "textObfuscationCharacter", "Landroidx/compose/foundation/text/m5;", "keyboardOptions", "Landroidx/compose/foundation/text/input/f;", "onKeyboardAction", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/material/zn;", "colors", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "g", "(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V", "d", "a", "Landroidx/compose/foundation/text/m5;", "SecureTextFieldKeyboardOptions", "b", "C", "DefaultObfuscationCharacter", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSecureTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SecureTextField.kt\nandroidx/compose/material/SecureTextFieldKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,309:1\n75#2:310\n75#2:319\n75#2:328\n1047#3,6:311\n1047#3,6:320\n1047#3,6:329\n646#4:317\n635#4:318\n646#4:326\n635#4:327\n1#5:335\n*S KotlinDebug\n*F\n+ 1 SecureTextField.kt\nandroidx/compose/material/SecureTextFieldKt\n*L\n108#1:310\n230#1:319\n251#1:328\n124#1:311,6\n246#1:320,6\n262#1:329,6\n126#1:317\n126#1:318\n248#1:326\n248#1:327\n*E\n"})
public final class ii {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.text.m5 f17629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char f17630b = 8226;

    /* JADX INFO: compiled from: SecureTextField.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "innerTextField", "<anonymous>", "(Lkotlin/jvm/functions/Function0;)V"}, k = 3, mv = {2, 1, 0})
    static final class a implements androidx.compose.foundation.text.input.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.q f17631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f17632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f17633c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f17634d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f17635e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f17636f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f17637g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f17638h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f17639i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ zn f17640j;

        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.compose.foundation.text.input.q qVar, boolean z10, androidx.compose.foundation.interaction.j jVar, boolean z11, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, androidx.compose.ui.graphics.j5 j5Var, zn znVar) {
            this.f17631a = qVar;
            this.f17632b = z10;
            this.f17633c = jVar;
            this.f17634d = z11;
            this.f17635e = function2;
            this.f17636f = function22;
            this.f17637g = function23;
            this.f17638h = function24;
            this.f17639i = j5Var;
            this.f17640j = znVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @androidx.compose.runtime.internal.k0(endOffset = 16668, key = 910489071, startOffset = 16549)
        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public static final Unit d(boolean z10, boolean z11, androidx.compose.foundation.interaction.j jVar, zn znVar, androidx.compose.ui.graphics.j5 j5Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(910489071, i10, -1, "androidx.compose.material.OutlinedSecureTextField.<no name provided>.Decoration.<anonymous> (SecureTextField.kt:297)");
                }
                ko.f17959a.i(z10, z11, jVar, znVar, j5Var, 0.0f, 0.0f, h0Var, 12582912, 96);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0Var.E();
            }
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(a aVar, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
            aVar.a(function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
            return Unit.f107790a;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // androidx.compose.foundation.text.input.o
        @androidx.compose.runtime.internal.k0(endOffset = 16693, key = -741592697, startOffset = 15894)
        @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
        @androidx.compose.runtime.q
        public final void a(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10) {
            int i11;
            androidx.compose.runtime.h0 h0Var2;
            final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22 = function2;
            androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-741592697);
            if ((i10 & 6) == 0) {
                i11 = i10 | (h0VarA0.t0(function22) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if ((i10 & 48) == 0) {
                i11 |= h0VarA0.M(this) ? 32 : 16;
            }
            if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-741592697, i11, -1, "androidx.compose.material.OutlinedSecureTextField.<no name provided>.Decoration (SecureTextField.kt:282)");
                }
                ko koVar = ko.f17959a;
                String string = this.f17631a.q().toString();
                androidx.compose.ui.text.input.j1 j1VarC = androidx.compose.ui.text.input.j1.f36709a.c();
                final boolean z10 = this.f17632b;
                final androidx.compose.foundation.interaction.j jVar = this.f17633c;
                final boolean z11 = this.f17634d;
                Function2<androidx.compose.runtime.h0, Integer, Unit> function23 = this.f17635e;
                Function2<androidx.compose.runtime.h0, Integer, Unit> function24 = this.f17636f;
                Function2<androidx.compose.runtime.h0, Integer, Unit> function25 = this.f17637g;
                Function2<androidx.compose.runtime.h0, Integer, Unit> function26 = this.f17638h;
                final androidx.compose.ui.graphics.j5 j5Var = this.f17639i;
                final zn znVar = this.f17640j;
                h0Var2 = h0VarA0;
                function22 = function2;
                koVar.l(string, function22, z10, true, j1VarC, jVar, z11, function23, function24, function25, function26, j5Var, znVar, null, androidx.compose.runtime.internal.a0.e(910489071, true, new Function2() { // from class: androidx.compose.material.gi
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ii.a.d(z10, z11, jVar, znVar, j5Var, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                }, h0VarA0, 54), h0Var2, ((i11 << 3) & org.objectweb.asm.w.Y1) | 27648, 221184, 8192);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0Var2 = h0VarA0;
                h0Var2.E();
            }
            androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.hi
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ii.a.e(this.f17460a, function22, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: SecureTextField.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "innerTextField", "<anonymous>", "(Lkotlin/jvm/functions/Function0;)V"}, k = 3, mv = {2, 1, 0})
    static final class b implements androidx.compose.foundation.text.input.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.q f17641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f17642b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f17643c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f17644d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f17645e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f17646f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f17647g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f17648h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f17649i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ zn f17650j;

        /* JADX WARN: Multi-variable type inference failed */
        b(androidx.compose.foundation.text.input.q qVar, boolean z10, androidx.compose.foundation.interaction.j jVar, boolean z11, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, androidx.compose.ui.graphics.j5 j5Var, zn znVar) {
            this.f17641a = qVar;
            this.f17642b = z10;
            this.f17643c = jVar;
            this.f17644d = z11;
            this.f17645e = function2;
            this.f17646f = function22;
            this.f17647g = function23;
            this.f17648h = function24;
            this.f17649i = j5Var;
            this.f17650j = znVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(b bVar, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
            bVar.a(function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
            return Unit.f107790a;
        }

        @Override // androidx.compose.foundation.text.input.o
        @androidx.compose.runtime.internal.k0(endOffset = 8973, key = -1564434043, startOffset = 8328)
        @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
        @androidx.compose.runtime.q
        public final void a(final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10) {
            int i11;
            androidx.compose.runtime.h0 h0Var2;
            androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1564434043);
            if ((i10 & 6) == 0) {
                i11 = i10 | (h0VarA0.t0(function2) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if ((i10 & 48) == 0) {
                i11 |= h0VarA0.M(this) ? 32 : 16;
            }
            if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1564434043, i11, -1, "androidx.compose.material.SecureTextField.<no name provided>.Decoration (SecureTextField.kt:148)");
                }
                h0Var2 = h0VarA0;
                ko.f17959a.r(this.f17641a.q().toString(), function2, this.f17642b, true, androidx.compose.ui.text.input.j1.f36709a.c(), this.f17643c, this.f17644d, this.f17645e, this.f17646f, this.f17647g, this.f17648h, this.f17649i, this.f17650j, null, h0Var2, ((i11 << 3) & org.objectweb.asm.w.Y1) | 27648, 24576, 8192);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0Var2 = h0VarA0;
                h0Var2.E();
            }
            androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.ji
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ii.b.c(this.f17851a, function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
    }

    static {
        Boolean bool = Boolean.FALSE;
        androidx.compose.ui.text.input.b0.f36631b.getClass();
        f17629a = new androidx.compose.foundation.text.m5(0, bool, androidx.compose.ui.text.input.b0.f36639j, 0, (androidx.compose.ui.text.input.p0) null, (Boolean) null, (a1.e) null, org.objectweb.asm.w.f117675h2, (DefaultConstructorMarker) null);
    }

    public static Unit b(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:291:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012b  */
    @androidx.compose.runtime.internal.k0(endOffset = 16702, key = -1856037588, startOffset = 13233)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(@qd.l final androidx.compose.foundation.text.input.q qVar, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, boolean z11, @qd.m androidx.compose.foundation.text.input.c cVar, int i10, char c10, @qd.m androidx.compose.foundation.text.m5 m5Var, @qd.m androidx.compose.foundation.text.input.f fVar, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m zn znVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12, final int i13) {
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        boolean z12;
        androidx.compose.ui.text.v4 v4Var2;
        int i16;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        int i17;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        int i18;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        androidx.compose.runtime.h0 h0Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        final boolean z13;
        final androidx.compose.foundation.text.m5 m5Var2;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final zn znVar2;
        final androidx.compose.foundation.interaction.j jVar2;
        final boolean z14;
        final androidx.compose.ui.text.v4 v4Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211;
        final androidx.compose.foundation.text.input.c cVar2;
        final int i32;
        final char c11;
        final androidx.compose.foundation.text.input.f fVar2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.ui.text.v4 v4Var4;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function214;
        int iB;
        androidx.compose.ui.graphics.j5 j5VarX;
        androidx.compose.runtime.h0 h0Var3;
        zn znVarD;
        int i33;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.foundation.text.input.f fVar3;
        zn znVar3;
        int i34;
        androidx.compose.ui.text.v4 v4Var5;
        int i35;
        boolean z15;
        androidx.compose.foundation.text.input.c cVar3;
        int i36;
        char c12;
        androidx.compose.foundation.text.m5 m5Var3;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.ui.text.v4 v4Var6;
        boolean z16;
        androidx.compose.ui.g0 g0VarW;
        int i37;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1856037588);
        if ((i11 & 6) == 0) {
            i14 = (h0VarA0.M(qVar) ? 4 : 2) | i11;
        } else {
            i14 = i11;
        }
        int i38 = i13 & 2;
        if (i38 != 0) {
            i14 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                g0Var2 = g0Var;
                i14 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i15 = i13 & 4;
            if (i15 == 0) {
                i14 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                    z12 = z10;
                    i14 |= h0VarA0.P(z12) ? 256 : 128;
                }
                if ((i11 & 3072) == 0) {
                    if ((i13 & 8) == 0) {
                        v4Var2 = v4Var;
                        if (h0VarA0.M(v4Var2)) {
                            i37 = 2048;
                        }
                        i14 |= i37;
                    } else {
                        v4Var2 = v4Var;
                    }
                    i37 = 1024;
                    i14 |= i37;
                } else {
                    v4Var2 = v4Var;
                }
                i16 = i13 & 16;
                int i39 = 8192;
                if (i16 != 0) {
                    i14 |= 24576;
                } else {
                    if ((i11 & 24576) == 0) {
                        function25 = function2;
                        i14 |= h0VarA0.t0(function25) ? 16384 : 8192;
                    }
                    i17 = i13 & 32;
                    if (i17 == 0) {
                        i14 |= n.c.f61245m;
                        function26 = function22;
                    } else {
                        function26 = function22;
                        if ((i11 & n.c.f61245m) == 0) {
                            i14 |= h0VarA0.t0(function26) ? 131072 : 65536;
                        }
                    }
                    i18 = i13 & 64;
                    if (i18 == 0) {
                        i14 |= 1572864;
                        function27 = function23;
                    } else {
                        function27 = function23;
                        if ((i11 & 1572864) == 0) {
                            i14 |= h0VarA0.t0(function27) ? 1048576 : 524288;
                        }
                    }
                    i19 = i13 & 128;
                    if (i19 == 0) {
                        i14 |= 12582912;
                    } else if ((i11 & 12582912) == 0) {
                        i14 |= h0VarA0.t0(function24) ? 8388608 : 4194304;
                    }
                    i20 = i13 & 256;
                    if (i20 == 0) {
                        i14 |= 100663296;
                    } else {
                        if ((i11 & 100663296) == 0) {
                            i21 = i20;
                            i14 |= h0VarA0.P(z11) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i22 = i13 & 512;
                        if (i22 == 0) {
                            if ((i11 & 805306368) == 0) {
                                i23 = i22;
                                i14 |= h0VarA0.M(cVar) ? 536870912 : 268435456;
                            }
                            if ((i12 & 6) != 0) {
                                i24 = i12 | (((i13 & 1024) == 0 && h0VarA0.T(i10)) ? 4 : 2);
                            } else {
                                i24 = i12;
                            }
                            i25 = i13 & 2048;
                            if (i25 == 0) {
                                i24 |= 48;
                                i26 = i25;
                            } else if ((i12 & 48) == 0) {
                                i26 = i25;
                                i24 |= h0VarA0.W(c10) ? 32 : 16;
                            } else {
                                i26 = i25;
                            }
                            int i40 = i24;
                            i27 = i13 & 4096;
                            if (i27 == 0) {
                                i28 = i40 | androidx.media3.exoplayer.i5.R0;
                            } else {
                                int i41 = i40;
                                if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                                    i41 |= h0VarA0.M(m5Var) ? 256 : 128;
                                }
                                i28 = i41;
                            }
                            i29 = i13 & 8192;
                            if (i29 == 0) {
                                i30 = i28 | 3072;
                            } else {
                                int i42 = i28;
                                if ((i12 & 3072) == 0) {
                                    i30 = i42 | (h0VarA0.M(fVar) ? 2048 : 1024);
                                } else {
                                    i30 = i42;
                                }
                            }
                            if ((i12 & 24576) == 0) {
                                if ((i13 & 16384) == 0 && h0VarA0.M(j5Var)) {
                                    i39 = 16384;
                                }
                                i30 |= i39;
                            }
                            if ((i12 & n.c.f61245m) == 0) {
                                i30 |= ((i13 & 32768) == 0 && h0VarA0.M(znVar)) ? 131072 : 65536;
                            }
                            i31 = i13 & 65536;
                            if (i31 == 0) {
                                i30 |= 1572864;
                            } else if ((i12 & 1572864) == 0) {
                                i30 |= h0VarA0.M(jVar) ? 1048576 : 524288;
                            }
                            if (h0VarA0.r((i14 & 306783379) == 306783378 || (i30 & 599187) != 599186, i14 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                function28 = function24;
                                z13 = z11;
                                m5Var2 = m5Var;
                                j5Var2 = j5Var;
                                znVar2 = znVar;
                                jVar2 = jVar;
                                z14 = z12;
                                v4Var3 = v4Var2;
                                function29 = function25;
                                function210 = function26;
                                g0Var3 = g0Var2;
                                function211 = function27;
                                cVar2 = cVar;
                                i32 = i10;
                                c11 = c10;
                                fVar2 = fVar;
                            } else {
                                h0VarA0.u0();
                                if ((i11 & 1) == 0 || h0VarA0.H()) {
                                    g0Var4 = i38 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                    boolean z17 = i15 != 0 ? true : z12;
                                    if ((i13 & 8) != 0) {
                                        i14 &= -7169;
                                        v4Var4 = (androidx.compose.ui.text.v4) h0VarA0.f0(hq.A());
                                    } else {
                                        v4Var4 = v4Var2;
                                    }
                                    int i43 = i14;
                                    function212 = i16 != 0 ? null : function25;
                                    Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function215 = i17 != 0 ? null : function26;
                                    function213 = i18 != 0 ? null : function27;
                                    function214 = i19 != 0 ? null : function24;
                                    boolean z18 = i21 != 0 ? false : z11;
                                    androidx.compose.foundation.text.input.c cVar4 = i23 != 0 ? null : cVar;
                                    if ((i13 & 1024) != 0) {
                                        androidx.compose.foundation.text.input.u.f14649b.getClass();
                                        i30 &= -15;
                                        iB = androidx.compose.foundation.text.input.u.b();
                                    } else {
                                        iB = i10;
                                    }
                                    char c13 = i26 != 0 ? (char) 8226 : c10;
                                    androidx.compose.foundation.text.m5 m5Var4 = i27 != 0 ? f17629a : m5Var;
                                    androidx.compose.foundation.text.input.f fVar4 = i29 != 0 ? null : fVar;
                                    if ((i13 & 16384) != 0) {
                                        i30 &= -57345;
                                        j5VarX = ko.f17959a.x(h0VarA0, 6);
                                    } else {
                                        j5VarX = j5Var;
                                    }
                                    int i44 = i30;
                                    if ((i13 & 32768) != 0) {
                                        znVarD = ko.f17959a.D(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, h0VarA0, 0, 0, 48, 2097151);
                                        h0Var3 = h0VarA0;
                                        i33 = i44 & (-458753);
                                    } else {
                                        h0Var3 = h0VarA0;
                                        znVarD = znVar;
                                        i33 = i44;
                                    }
                                    if (i31 != 0) {
                                        fVar3 = fVar4;
                                        znVar3 = znVarD;
                                        i34 = i33;
                                        z12 = z17;
                                        v4Var5 = v4Var4;
                                        i35 = i43;
                                        function26 = function215;
                                        z15 = z18;
                                        cVar3 = cVar4;
                                        i36 = iB;
                                        c12 = c13;
                                        m5Var3 = m5Var4;
                                        jVar3 = null;
                                    } else {
                                        jVar3 = jVar;
                                        fVar3 = fVar4;
                                        znVar3 = znVarD;
                                        i34 = i33;
                                        z12 = z17;
                                        v4Var5 = v4Var4;
                                        i35 = i43;
                                        function26 = function215;
                                        z15 = z18;
                                        cVar3 = cVar4;
                                        i36 = iB;
                                        c12 = c13;
                                        m5Var3 = m5Var4;
                                    }
                                } else {
                                    h0VarA0.E();
                                    if ((i13 & 8) != 0) {
                                        i14 &= -7169;
                                    }
                                    if ((i13 & 1024) != 0) {
                                        i30 &= -15;
                                    }
                                    if ((i13 & 16384) != 0) {
                                        i30 &= -57345;
                                    }
                                    if ((i13 & 32768) != 0) {
                                        i30 &= -458753;
                                    }
                                    function214 = function24;
                                    i36 = i10;
                                    j5VarX = j5Var;
                                    znVar3 = znVar;
                                    jVar3 = jVar;
                                    h0Var3 = h0VarA0;
                                    v4Var5 = v4Var2;
                                    function212 = function25;
                                    g0Var4 = g0Var2;
                                    function213 = function27;
                                    i34 = i30;
                                    z15 = z11;
                                    c12 = c10;
                                    m5Var3 = m5Var;
                                    fVar3 = fVar;
                                    i35 = i14;
                                    cVar3 = cVar;
                                }
                                h0Var3.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-1856037588, i35, i34, "androidx.compose.material.OutlinedSecureTextField (SecureTextField.kt:243)");
                                }
                                if (jVar3 == null) {
                                    h0Var3.N(194183759);
                                    Object objR0 = h0Var3.r0();
                                    if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR0 = androidx.compose.foundation.interaction.i.a();
                                        h0Var3.h0(objR0);
                                    }
                                    jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                                    h0Var3.J();
                                } else {
                                    h0Var3.N(-1240662648);
                                    h0Var3.J();
                                    jVar4 = jVar3;
                                }
                                h0Var3.N(-1240656902);
                                long jT = v4Var5.t();
                                if (jT == 16) {
                                    jT = znVar3.c(z12, h0Var3, ((i35 >> 6) & 14) | ((i34 >> 12) & org.objectweb.asm.w.Y1)).getValue().M();
                                }
                                long j10 = jT;
                                h0Var3.J();
                                androidx.compose.ui.text.v4 v4VarE0 = v4Var5.e0(new androidx.compose.ui.text.v4(j10, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.graphics.drawscope.i) null, 0, 0, 0L, (androidx.compose.ui.text.style.w) null, (androidx.compose.ui.text.b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 16777214, (DefaultConstructorMarker) null));
                                androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var3.f0(androidx.compose.ui.platform.o1.m());
                                if (function212 != null) {
                                    h0Var3.N(194660973);
                                    g0.a aVar = androidx.compose.ui.g0.O;
                                    v4Var6 = v4Var5;
                                    Object objR02 = h0Var3.r0();
                                    z16 = z12;
                                    if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR02 = new ei();
                                        h0Var3.h0(objR02);
                                    }
                                    g0VarW = androidx.compose.foundation.layout.d8.w(androidx.compose.ui.semantics.y.e(aVar, true, (Function1) objR02), 0.0f, eVar.H(uf.M()), 0.0f, 0.0f, 13, null);
                                    h0Var3.J();
                                } else {
                                    v4Var6 = v4Var5;
                                    z16 = z12;
                                    h0Var3.N(195046334);
                                    h0Var3.J();
                                    g0VarW = androidx.compose.ui.g0.O;
                                }
                                androidx.compose.ui.g0 g0VarW3 = g0Var4.w3(g0VarW);
                                xk.f19830b.getClass();
                                androidx.compose.ui.g0 g0VarL = yo.l(g0VarW3, z15, yk.a(xk.f19834f, h0Var3, 6));
                                ko koVar = ko.f17959a;
                                androidx.compose.ui.g0 g0VarA = androidx.compose.foundation.layout.u9.a(g0VarL, koVar.w(), koVar.v());
                                androidx.compose.foundation.interaction.j jVar5 = jVar4;
                                androidx.compose.ui.g0 g0Var5 = g0Var4;
                                boolean z19 = z15;
                                zn znVar4 = znVar3;
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function216 = function26;
                                boolean z20 = z16;
                                int i45 = i34 << 12;
                                androidx.compose.foundation.text.input.f fVar5 = fVar3;
                                androidx.compose.runtime.h0 h0Var4 = h0Var3;
                                androidx.compose.foundation.text.v.i(qVar, g0VarA, z20, false, cVar3, v4VarE0, m5Var3, fVar5, null, jVar5, new androidx.compose.ui.graphics.l5(znVar3.i(z15, h0Var3, ((i35 >> 24) & 14) | ((i34 >> 12) & org.objectweb.asm.w.Y1)).getValue().M(), null), new a(qVar, z16, jVar5, z19, function212, function216, function213, function214, j5VarX, znVar4), i36, c12, h0Var4, (i35 & 910) | ((i35 >> 15) & 57344) | (3670016 & i45) | (i45 & 29360128), (i34 << 6) & 8064, 264);
                                h0Var2 = h0Var4;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                v4Var3 = v4Var6;
                                z14 = z20;
                                m5Var2 = m5Var3;
                                fVar2 = fVar5;
                                i32 = i36;
                                c11 = c12;
                                jVar2 = jVar3;
                                g0Var3 = g0Var5;
                                function29 = function212;
                                function210 = function216;
                                function211 = function213;
                                z13 = z19;
                                j5Var2 = j5VarX;
                                znVar2 = znVar4;
                                cVar2 = cVar3;
                                function28 = function214;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.fi
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return ii.f(qVar, g0Var3, z14, v4Var3, function29, function210, function211, function28, z13, cVar2, i32, c11, m5Var2, fVar2, j5Var2, znVar2, jVar2, i11, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i14 |= 805306368;
                        i23 = i22;
                        if ((i12 & 6) != 0) {
                        }
                        i25 = i13 & 2048;
                        if (i25 == 0) {
                        }
                        int i402 = i24;
                        i27 = i13 & 4096;
                        if (i27 == 0) {
                        }
                        i29 = i13 & 8192;
                        if (i29 == 0) {
                        }
                        if ((i12 & 24576) == 0) {
                        }
                        if ((i12 & n.c.f61245m) == 0) {
                        }
                        i31 = i13 & 65536;
                        if (i31 == 0) {
                        }
                        if (h0VarA0.r((i14 & 306783379) == 306783378 || (i30 & 599187) != 599186, i14 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i21 = i20;
                    i22 = i13 & 512;
                    if (i22 == 0) {
                    }
                    i23 = i22;
                    if ((i12 & 6) != 0) {
                    }
                    i25 = i13 & 2048;
                    if (i25 == 0) {
                    }
                    int i4022 = i24;
                    i27 = i13 & 4096;
                    if (i27 == 0) {
                    }
                    i29 = i13 & 8192;
                    if (i29 == 0) {
                    }
                    if ((i12 & 24576) == 0) {
                    }
                    if ((i12 & n.c.f61245m) == 0) {
                    }
                    i31 = i13 & 65536;
                    if (i31 == 0) {
                    }
                    if (h0VarA0.r((i14 & 306783379) == 306783378 || (i30 & 599187) != 599186, i14 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                function25 = function2;
                i17 = i13 & 32;
                if (i17 == 0) {
                }
                i18 = i13 & 64;
                if (i18 == 0) {
                }
                i19 = i13 & 128;
                if (i19 == 0) {
                }
                i20 = i13 & 256;
                if (i20 == 0) {
                }
                i21 = i20;
                i22 = i13 & 512;
                if (i22 == 0) {
                }
                i23 = i22;
                if ((i12 & 6) != 0) {
                }
                i25 = i13 & 2048;
                if (i25 == 0) {
                }
                int i40222 = i24;
                i27 = i13 & 4096;
                if (i27 == 0) {
                }
                i29 = i13 & 8192;
                if (i29 == 0) {
                }
                if ((i12 & 24576) == 0) {
                }
                if ((i12 & n.c.f61245m) == 0) {
                }
                i31 = i13 & 65536;
                if (i31 == 0) {
                }
                if (h0VarA0.r((i14 & 306783379) == 306783378 || (i30 & 599187) != 599186, i14 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z12 = z10;
            if ((i11 & 3072) == 0) {
            }
            i16 = i13 & 16;
            int i392 = 8192;
            if (i16 != 0) {
            }
            function25 = function2;
            i17 = i13 & 32;
            if (i17 == 0) {
            }
            i18 = i13 & 64;
            if (i18 == 0) {
            }
            i19 = i13 & 128;
            if (i19 == 0) {
            }
            i20 = i13 & 256;
            if (i20 == 0) {
            }
            i21 = i20;
            i22 = i13 & 512;
            if (i22 == 0) {
            }
            i23 = i22;
            if ((i12 & 6) != 0) {
            }
            i25 = i13 & 2048;
            if (i25 == 0) {
            }
            int i402222 = i24;
            i27 = i13 & 4096;
            if (i27 == 0) {
            }
            i29 = i13 & 8192;
            if (i29 == 0) {
            }
            if ((i12 & 24576) == 0) {
            }
            if ((i12 & n.c.f61245m) == 0) {
            }
            i31 = i13 & 65536;
            if (i31 == 0) {
            }
            if (h0VarA0.r((i14 & 306783379) == 306783378 || (i30 & 599187) != 599186, i14 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i15 = i13 & 4;
        if (i15 == 0) {
        }
        z12 = z10;
        if ((i11 & 3072) == 0) {
        }
        i16 = i13 & 16;
        int i3922 = 8192;
        if (i16 != 0) {
        }
        function25 = function2;
        i17 = i13 & 32;
        if (i17 == 0) {
        }
        i18 = i13 & 64;
        if (i18 == 0) {
        }
        i19 = i13 & 128;
        if (i19 == 0) {
        }
        i20 = i13 & 256;
        if (i20 == 0) {
        }
        i21 = i20;
        i22 = i13 & 512;
        if (i22 == 0) {
        }
        i23 = i22;
        if ((i12 & 6) != 0) {
        }
        i25 = i13 & 2048;
        if (i25 == 0) {
        }
        int i4022222 = i24;
        i27 = i13 & 4096;
        if (i27 == 0) {
        }
        i29 = i13 & 8192;
        if (i29 == 0) {
        }
        if ((i12 & 24576) == 0) {
        }
        if ((i12 & n.c.f61245m) == 0) {
        }
        i31 = i13 & 65536;
        if (i31 == 0) {
        }
        if (h0VarA0.r((i14 & 306783379) == 306783378 || (i30 & 599187) != 599186, i14 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    private static final Unit e(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(androidx.compose.foundation.text.input.q qVar, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.ui.text.v4 v4Var, Function2 function2, Function2 function22, Function2 function23, Function2 function24, boolean z11, androidx.compose.foundation.text.input.c cVar, int i10, char c10, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.input.f fVar, androidx.compose.ui.graphics.j5 j5Var, zn znVar, androidx.compose.foundation.interaction.j jVar, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        d(qVar, g0Var, z10, v4Var, function2, function22, function23, function24, z11, cVar, i10, c10, m5Var, fVar, j5Var, znVar, jVar, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12), i13);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:284:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012b  */
    @androidx.compose.runtime.internal.k0(endOffset = 8982, key = -308805078, startOffset = 6191)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(@qd.l final androidx.compose.foundation.text.input.q qVar, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, boolean z11, @qd.m androidx.compose.foundation.text.input.c cVar, int i10, char c10, @qd.m androidx.compose.foundation.text.m5 m5Var, @qd.m androidx.compose.foundation.text.input.f fVar, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m zn znVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12, final int i13) {
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        boolean z12;
        androidx.compose.ui.text.v4 v4Var2;
        int i16;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        int i17;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        int i18;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        androidx.compose.runtime.h0 h0Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        final boolean z13;
        final androidx.compose.foundation.text.m5 m5Var2;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final zn znVar2;
        final androidx.compose.foundation.interaction.j jVar2;
        final boolean z14;
        final androidx.compose.ui.text.v4 v4Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211;
        final androidx.compose.foundation.text.input.c cVar2;
        final int i32;
        final char c11;
        final androidx.compose.foundation.text.input.f fVar2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.text.v4 v4Var4;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function214;
        boolean z15;
        int iB;
        androidx.compose.foundation.text.input.f fVar3;
        androidx.compose.ui.graphics.j5 j5VarY;
        androidx.compose.runtime.h0 h0Var3;
        zn znVarG;
        int i33;
        androidx.compose.foundation.interaction.j jVar3;
        int i34;
        androidx.compose.ui.text.v4 v4Var5;
        int i35;
        androidx.compose.foundation.text.input.c cVar3;
        int i36;
        char c12;
        androidx.compose.foundation.text.m5 m5Var3;
        androidx.compose.foundation.interaction.j jVar4;
        int i37;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-308805078);
        if ((i11 & 6) == 0) {
            i14 = (h0VarA0.M(qVar) ? 4 : 2) | i11;
        } else {
            i14 = i11;
        }
        int i38 = i13 & 2;
        if (i38 != 0) {
            i14 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                g0Var2 = g0Var;
                i14 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i15 = i13 & 4;
            if (i15 == 0) {
                i14 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                    z12 = z10;
                    i14 |= h0VarA0.P(z12) ? 256 : 128;
                }
                if ((i11 & 3072) == 0) {
                    if ((i13 & 8) == 0) {
                        v4Var2 = v4Var;
                        if (h0VarA0.M(v4Var2)) {
                            i37 = 2048;
                        }
                        i14 |= i37;
                    } else {
                        v4Var2 = v4Var;
                    }
                    i37 = 1024;
                    i14 |= i37;
                } else {
                    v4Var2 = v4Var;
                }
                i16 = i13 & 16;
                int i39 = 8192;
                if (i16 != 0) {
                    i14 |= 24576;
                } else {
                    if ((i11 & 24576) == 0) {
                        function25 = function2;
                        i14 |= h0VarA0.t0(function25) ? 16384 : 8192;
                    }
                    i17 = i13 & 32;
                    if (i17 == 0) {
                        i14 |= n.c.f61245m;
                        function26 = function22;
                    } else {
                        function26 = function22;
                        if ((i11 & n.c.f61245m) == 0) {
                            i14 |= h0VarA0.t0(function26) ? 131072 : 65536;
                        }
                    }
                    i18 = i13 & 64;
                    if (i18 == 0) {
                        i14 |= 1572864;
                        function27 = function23;
                    } else {
                        function27 = function23;
                        if ((i11 & 1572864) == 0) {
                            i14 |= h0VarA0.t0(function27) ? 1048576 : 524288;
                        }
                    }
                    i19 = i13 & 128;
                    if (i19 == 0) {
                        i14 |= 12582912;
                    } else if ((i11 & 12582912) == 0) {
                        i14 |= h0VarA0.t0(function24) ? 8388608 : 4194304;
                    }
                    i20 = i13 & 256;
                    if (i20 == 0) {
                        i14 |= 100663296;
                    } else {
                        if ((i11 & 100663296) == 0) {
                            i21 = i20;
                            i14 |= h0VarA0.P(z11) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i22 = i13 & 512;
                        if (i22 == 0) {
                            if ((i11 & 805306368) == 0) {
                                i23 = i22;
                                i14 |= h0VarA0.M(cVar) ? 536870912 : 268435456;
                            }
                            if ((i12 & 6) != 0) {
                                i24 = i12 | (((i13 & 1024) == 0 && h0VarA0.T(i10)) ? 4 : 2);
                            } else {
                                i24 = i12;
                            }
                            i25 = i13 & 2048;
                            if (i25 == 0) {
                                i24 |= 48;
                                i26 = i25;
                            } else if ((i12 & 48) == 0) {
                                i26 = i25;
                                i24 |= h0VarA0.W(c10) ? 32 : 16;
                            } else {
                                i26 = i25;
                            }
                            int i40 = i24;
                            i27 = i13 & 4096;
                            if (i27 == 0) {
                                i28 = i40 | androidx.media3.exoplayer.i5.R0;
                            } else {
                                int i41 = i40;
                                if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                                    i41 |= h0VarA0.M(m5Var) ? 256 : 128;
                                }
                                i28 = i41;
                            }
                            i29 = i13 & 8192;
                            if (i29 == 0) {
                                i30 = i28 | 3072;
                            } else {
                                int i42 = i28;
                                if ((i12 & 3072) == 0) {
                                    i30 = i42 | (h0VarA0.M(fVar) ? 2048 : 1024);
                                } else {
                                    i30 = i42;
                                }
                            }
                            if ((i12 & 24576) == 0) {
                                if ((i13 & 16384) == 0 && h0VarA0.M(j5Var)) {
                                    i39 = 16384;
                                }
                                i30 |= i39;
                            }
                            if ((i12 & n.c.f61245m) == 0) {
                                i30 |= ((i13 & 32768) == 0 && h0VarA0.M(znVar)) ? 131072 : 65536;
                            }
                            i31 = i13 & 65536;
                            if (i31 == 0) {
                                i30 |= 1572864;
                            } else if ((i12 & 1572864) == 0) {
                                i30 |= h0VarA0.M(jVar) ? 1048576 : 524288;
                            }
                            if (h0VarA0.r((i14 & 306783379) == 306783378 || (i30 & 599187) != 599186, i14 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                function28 = function24;
                                z13 = z11;
                                m5Var2 = m5Var;
                                j5Var2 = j5Var;
                                znVar2 = znVar;
                                jVar2 = jVar;
                                z14 = z12;
                                v4Var3 = v4Var2;
                                function29 = function25;
                                function210 = function26;
                                g0Var3 = g0Var2;
                                function211 = function27;
                                cVar2 = cVar;
                                i32 = i10;
                                c11 = c10;
                                fVar2 = fVar;
                            } else {
                                h0VarA0.u0();
                                if ((i11 & 1) == 0 || h0VarA0.H()) {
                                    androidx.compose.ui.g0 g0Var4 = i38 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                    boolean z16 = i15 != 0 ? true : z12;
                                    if ((i13 & 8) != 0) {
                                        i14 &= -7169;
                                        v4Var4 = (androidx.compose.ui.text.v4) h0VarA0.f0(hq.A());
                                    } else {
                                        v4Var4 = v4Var2;
                                    }
                                    int i43 = i14;
                                    function212 = i16 != 0 ? null : function25;
                                    Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function215 = i17 != 0 ? null : function26;
                                    function213 = i18 != 0 ? null : function27;
                                    function214 = i19 != 0 ? null : function24;
                                    z15 = i21 != 0 ? false : z11;
                                    androidx.compose.foundation.text.input.c cVar4 = i23 != 0 ? null : cVar;
                                    if ((i13 & 1024) != 0) {
                                        androidx.compose.foundation.text.input.u.f14649b.getClass();
                                        i30 &= -15;
                                        iB = androidx.compose.foundation.text.input.u.b();
                                    } else {
                                        iB = i10;
                                    }
                                    char c13 = i26 != 0 ? (char) 8226 : c10;
                                    androidx.compose.foundation.text.m5 m5Var4 = i27 != 0 ? f17629a : m5Var;
                                    fVar3 = i29 != 0 ? null : fVar;
                                    if ((i13 & 16384) != 0) {
                                        i30 &= -57345;
                                        j5VarY = ko.f17959a.y(h0VarA0, 6);
                                    } else {
                                        j5VarY = j5Var;
                                    }
                                    int i44 = i30;
                                    if ((i13 & 32768) != 0) {
                                        znVarG = ko.f17959a.G(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, h0VarA0, 0, 0, 48, 2097151);
                                        h0Var3 = h0VarA0;
                                        i33 = i44 & (-458753);
                                    } else {
                                        h0Var3 = h0VarA0;
                                        znVarG = znVar;
                                        i33 = i44;
                                    }
                                    if (i31 != 0) {
                                        g0Var2 = g0Var4;
                                        i34 = i33;
                                        z12 = z16;
                                        v4Var5 = v4Var4;
                                        i35 = i43;
                                        function26 = function215;
                                        cVar3 = cVar4;
                                        i36 = iB;
                                        c12 = c13;
                                        m5Var3 = m5Var4;
                                        jVar3 = null;
                                    } else {
                                        jVar3 = jVar;
                                        g0Var2 = g0Var4;
                                        i34 = i33;
                                        z12 = z16;
                                        v4Var5 = v4Var4;
                                        i35 = i43;
                                        function26 = function215;
                                        cVar3 = cVar4;
                                        i36 = iB;
                                        c12 = c13;
                                        m5Var3 = m5Var4;
                                    }
                                } else {
                                    h0VarA0.E();
                                    if ((i13 & 8) != 0) {
                                        i14 &= -7169;
                                    }
                                    if ((i13 & 1024) != 0) {
                                        i30 &= -15;
                                    }
                                    if ((i13 & 16384) != 0) {
                                        i30 &= -57345;
                                    }
                                    if ((i13 & 32768) != 0) {
                                        i30 &= -458753;
                                    }
                                    function214 = function24;
                                    z15 = z11;
                                    i36 = i10;
                                    fVar3 = fVar;
                                    j5VarY = j5Var;
                                    jVar3 = jVar;
                                    h0Var3 = h0VarA0;
                                    v4Var5 = v4Var2;
                                    i35 = i14;
                                    function212 = function25;
                                    function213 = function27;
                                    i34 = i30;
                                    cVar3 = cVar;
                                    c12 = c10;
                                    m5Var3 = m5Var;
                                    znVarG = znVar;
                                }
                                h0Var3.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-308805078, i35, i34, "androidx.compose.material.SecureTextField (SecureTextField.kt:121)");
                                }
                                if (jVar3 == null) {
                                    h0Var3.N(208844689);
                                    Object objR0 = h0Var3.r0();
                                    if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR0 = androidx.compose.foundation.interaction.i.a();
                                        h0Var3.h0(objR0);
                                    }
                                    jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                                    h0Var3.J();
                                } else {
                                    h0Var3.N(-408905722);
                                    h0Var3.J();
                                    jVar4 = jVar3;
                                }
                                h0Var3.N(-408899976);
                                long jT = v4Var5.t();
                                if (jT == 16) {
                                    jT = znVarG.c(z12, h0Var3, ((i35 >> 6) & 14) | ((i34 >> 12) & org.objectweb.asm.w.Y1)).getValue().M();
                                }
                                long j10 = jT;
                                h0Var3.J();
                                androidx.compose.ui.text.v4 v4VarE0 = v4Var5.e0(new androidx.compose.ui.text.v4(j10, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.graphics.drawscope.i) null, 0, 0, 0L, (androidx.compose.ui.text.style.w) null, (androidx.compose.ui.text.b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 16777214, (DefaultConstructorMarker) null));
                                ko koVar = ko.f17959a;
                                zn znVar3 = znVarG;
                                boolean z17 = z12;
                                androidx.compose.ui.g0 g0Var5 = g0Var2;
                                boolean z18 = z15;
                                androidx.compose.ui.g0 g0VarB = ko.B(koVar, g0Var5, z17, z18, jVar4, znVar3, 0.0f, 0.0f, 48, null);
                                xk.f19830b.getClass();
                                androidx.compose.ui.text.v4 v4Var6 = v4Var5;
                                androidx.compose.ui.g0 g0VarA = androidx.compose.foundation.layout.u9.a(yo.l(g0VarB, z18, yk.a(xk.f19834f, h0Var3, 6)), koVar.w(), koVar.v());
                                int i45 = i34;
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function216 = function26;
                                int i46 = i45 << 12;
                                androidx.compose.foundation.text.input.f fVar4 = fVar3;
                                androidx.compose.runtime.h0 h0Var4 = h0Var3;
                                androidx.compose.foundation.text.v.i(qVar, g0VarA, z17, false, cVar3, v4VarE0, m5Var3, fVar4, null, jVar4, new androidx.compose.ui.graphics.l5(znVar3.i(z18, h0Var3, ((i35 >> 24) & 14) | ((i45 >> 12) & org.objectweb.asm.w.Y1)).getValue().M(), null), new b(qVar, z17, jVar4, z18, function212, function216, function213, function214, j5VarY, znVar3), i36, c12, h0Var4, (i35 & 910) | ((i35 >> 15) & 57344) | (3670016 & i46) | (i46 & 29360128), (i45 << 6) & 8064, 264);
                                h0Var2 = h0Var4;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                v4Var3 = v4Var6;
                                m5Var2 = m5Var3;
                                fVar2 = fVar4;
                                i32 = i36;
                                c11 = c12;
                                jVar2 = jVar3;
                                g0Var3 = g0Var5;
                                z14 = z17;
                                function29 = function212;
                                function210 = function216;
                                function211 = function213;
                                z13 = z18;
                                j5Var2 = j5VarY;
                                znVar2 = znVar3;
                                cVar2 = cVar3;
                                function28 = function214;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.di
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return ii.h(qVar, g0Var3, z14, v4Var3, function29, function210, function211, function28, z13, cVar2, i32, c11, m5Var2, fVar2, j5Var2, znVar2, jVar2, i11, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i14 |= 805306368;
                        i23 = i22;
                        if ((i12 & 6) != 0) {
                        }
                        i25 = i13 & 2048;
                        if (i25 == 0) {
                        }
                        int i402 = i24;
                        i27 = i13 & 4096;
                        if (i27 == 0) {
                        }
                        i29 = i13 & 8192;
                        if (i29 == 0) {
                        }
                        if ((i12 & 24576) == 0) {
                        }
                        if ((i12 & n.c.f61245m) == 0) {
                        }
                        i31 = i13 & 65536;
                        if (i31 == 0) {
                        }
                        if (h0VarA0.r((i14 & 306783379) == 306783378 || (i30 & 599187) != 599186, i14 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i21 = i20;
                    i22 = i13 & 512;
                    if (i22 == 0) {
                    }
                    i23 = i22;
                    if ((i12 & 6) != 0) {
                    }
                    i25 = i13 & 2048;
                    if (i25 == 0) {
                    }
                    int i4022 = i24;
                    i27 = i13 & 4096;
                    if (i27 == 0) {
                    }
                    i29 = i13 & 8192;
                    if (i29 == 0) {
                    }
                    if ((i12 & 24576) == 0) {
                    }
                    if ((i12 & n.c.f61245m) == 0) {
                    }
                    i31 = i13 & 65536;
                    if (i31 == 0) {
                    }
                    if (h0VarA0.r((i14 & 306783379) == 306783378 || (i30 & 599187) != 599186, i14 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                function25 = function2;
                i17 = i13 & 32;
                if (i17 == 0) {
                }
                i18 = i13 & 64;
                if (i18 == 0) {
                }
                i19 = i13 & 128;
                if (i19 == 0) {
                }
                i20 = i13 & 256;
                if (i20 == 0) {
                }
                i21 = i20;
                i22 = i13 & 512;
                if (i22 == 0) {
                }
                i23 = i22;
                if ((i12 & 6) != 0) {
                }
                i25 = i13 & 2048;
                if (i25 == 0) {
                }
                int i40222 = i24;
                i27 = i13 & 4096;
                if (i27 == 0) {
                }
                i29 = i13 & 8192;
                if (i29 == 0) {
                }
                if ((i12 & 24576) == 0) {
                }
                if ((i12 & n.c.f61245m) == 0) {
                }
                i31 = i13 & 65536;
                if (i31 == 0) {
                }
                if (h0VarA0.r((i14 & 306783379) == 306783378 || (i30 & 599187) != 599186, i14 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z12 = z10;
            if ((i11 & 3072) == 0) {
            }
            i16 = i13 & 16;
            int i392 = 8192;
            if (i16 != 0) {
            }
            function25 = function2;
            i17 = i13 & 32;
            if (i17 == 0) {
            }
            i18 = i13 & 64;
            if (i18 == 0) {
            }
            i19 = i13 & 128;
            if (i19 == 0) {
            }
            i20 = i13 & 256;
            if (i20 == 0) {
            }
            i21 = i20;
            i22 = i13 & 512;
            if (i22 == 0) {
            }
            i23 = i22;
            if ((i12 & 6) != 0) {
            }
            i25 = i13 & 2048;
            if (i25 == 0) {
            }
            int i402222 = i24;
            i27 = i13 & 4096;
            if (i27 == 0) {
            }
            i29 = i13 & 8192;
            if (i29 == 0) {
            }
            if ((i12 & 24576) == 0) {
            }
            if ((i12 & n.c.f61245m) == 0) {
            }
            i31 = i13 & 65536;
            if (i31 == 0) {
            }
            if (h0VarA0.r((i14 & 306783379) == 306783378 || (i30 & 599187) != 599186, i14 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i15 = i13 & 4;
        if (i15 == 0) {
        }
        z12 = z10;
        if ((i11 & 3072) == 0) {
        }
        i16 = i13 & 16;
        int i3922 = 8192;
        if (i16 != 0) {
        }
        function25 = function2;
        i17 = i13 & 32;
        if (i17 == 0) {
        }
        i18 = i13 & 64;
        if (i18 == 0) {
        }
        i19 = i13 & 128;
        if (i19 == 0) {
        }
        i20 = i13 & 256;
        if (i20 == 0) {
        }
        i21 = i20;
        i22 = i13 & 512;
        if (i22 == 0) {
        }
        i23 = i22;
        if ((i12 & 6) != 0) {
        }
        i25 = i13 & 2048;
        if (i25 == 0) {
        }
        int i4022222 = i24;
        i27 = i13 & 4096;
        if (i27 == 0) {
        }
        i29 = i13 & 8192;
        if (i29 == 0) {
        }
        if ((i12 & 24576) == 0) {
        }
        if ((i12 & n.c.f61245m) == 0) {
        }
        i31 = i13 & 65536;
        if (i31 == 0) {
        }
        if (h0VarA0.r((i14 & 306783379) == 306783378 || (i30 & 599187) != 599186, i14 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(androidx.compose.foundation.text.input.q qVar, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.ui.text.v4 v4Var, Function2 function2, Function2 function22, Function2 function23, Function2 function24, boolean z11, androidx.compose.foundation.text.input.c cVar, int i10, char c10, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.input.f fVar, androidx.compose.ui.graphics.j5 j5Var, zn znVar, androidx.compose.foundation.interaction.j jVar, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        g(qVar, g0Var, z10, v4Var, function2, function22, function23, function24, z11, cVar, i10, c10, m5Var, fVar, j5Var, znVar, jVar, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12), i13);
        return Unit.f107790a;
    }
}