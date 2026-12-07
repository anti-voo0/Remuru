.class public final Landroidx/compose/material/ii;
.super Ljava/lang/Object;
.source "SecureTextField.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSecureTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SecureTextField.kt\nandroidx/compose/material/SecureTextFieldKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,309:1\n75#2:310\n75#2:319\n75#2:328\n1047#3,6:311\n1047#3,6:320\n1047#3,6:329\n646#4:317\n635#4:318\n646#4:326\n635#4:327\n1#5:335\n*S KotlinDebug\n*F\n+ 1 SecureTextField.kt\nandroidx/compose/material/SecureTextFieldKt\n*L\n108#1:310\n230#1:319\n251#1:328\n124#1:311,6\n246#1:320,6\n262#1:329,6\n126#1:317\n126#1:318\n248#1:326\n248#1:327\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u001a\u00f1\u0001\u0010 \u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0015\u0008\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\n2\u0015\u0008\u0002\u0010\u000c\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\n2\u0015\u0008\u0002\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\n2\u0015\u0008\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\n2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u00042\n\u0008\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u00142\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u00162\n\u0008\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0008\u0008\u0002\u0010\u001b\u001a\u00020\u001a2\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u001c2\n\u0008\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0007\u00a2\u0006\u0004\u0008 \u0010!\u001a\u00f1\u0001\u0010\"\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0015\u0008\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\n2\u0015\u0008\u0002\u0010\u000c\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\n2\u0015\u0008\u0002\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\n2\u0015\u0008\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\n2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u00042\n\u0008\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u00142\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u00162\n\u0008\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0008\u0008\u0002\u0010\u001b\u001a\u00020\u001a2\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u001c2\n\u0008\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0007\u00a2\u0006\u0004\u0008\"\u0010!\"\u0014\u0010%\u001a\u00020\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008#\u0010$\"\u0014\u0010(\u001a\u00020\u00148\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008&\u0010\'\u00a8\u0006)"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/q;",
        "state",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "",
        "enabled",
        "Landroidx/compose/ui/text/v4;",
        "textStyle",
        "Lkotlin/Function0;",
        "",
        "Landroidx/compose/runtime/q;",
        "label",
        "placeholder",
        "leadingIcon",
        "trailingIcon",
        "isError",
        "Landroidx/compose/foundation/text/input/c;",
        "inputTransformation",
        "Landroidx/compose/foundation/text/input/u;",
        "textObfuscationMode",
        "",
        "textObfuscationCharacter",
        "Landroidx/compose/foundation/text/m5;",
        "keyboardOptions",
        "Landroidx/compose/foundation/text/input/f;",
        "onKeyboardAction",
        "Landroidx/compose/ui/graphics/j5;",
        "shape",
        "Landroidx/compose/material/zn;",
        "colors",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "g",
        "(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V",
        "d",
        "a",
        "Landroidx/compose/foundation/text/m5;",
        "SecureTextFieldKeyboardOptions",
        "b",
        "C",
        "DefaultObfuscationCharacter",
        "material"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSecureTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SecureTextField.kt\nandroidx/compose/material/SecureTextFieldKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,309:1\n75#2:310\n75#2:319\n75#2:328\n1047#3,6:311\n1047#3,6:320\n1047#3,6:329\n646#4:317\n635#4:318\n646#4:326\n635#4:327\n1#5:335\n*S KotlinDebug\n*F\n+ 1 SecureTextField.kt\nandroidx/compose/material/SecureTextFieldKt\n*L\n108#1:310\n230#1:319\n251#1:328\n124#1:311,6\n246#1:320,6\n262#1:329,6\n126#1:317\n126#1:318\n248#1:326\n248#1:327\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Landroidx/compose/foundation/text/m5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:C = '\u2022'


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/m5;

    .line 3
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 5
    sget-object v1, Landroidx/compose/ui/text/input/b0;->b:Landroidx/compose/ui/text/input/b0$a;

    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->f()I

    .line 13
    move-result v3

    .line 14
    const/16 v8, 0x79

    .line 16
    const/4 v9, 0x0

    .line 17
    const/4 v1, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    const/4 v5, 0x0

    .line 20
    const/4 v6, 0x0

    .line 21
    const/4 v7, 0x0

    .line 22
    invoke-direct/range {v0 .. v9}, Landroidx/compose/foundation/text/m5;-><init>(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 25
    sput-object v0, Landroidx/compose/material/ii;->a:Landroidx/compose/foundation/text/m5;

    .line 27
    return-void
.end method

.method public static synthetic a(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Landroidx/compose/foundation/interaction/j;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p21}, Landroidx/compose/material/ii;->f(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Landroidx/compose/foundation/interaction/j;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static b(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Landroidx/compose/foundation/interaction/j;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p21}, Landroidx/compose/material/ii;->h(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Landroidx/compose/foundation/interaction/j;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final d(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V
    .locals 69
    .param p0    # Landroidx/compose/foundation/text/input/q;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/foundation/text/input/c;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p12    # Landroidx/compose/foundation/text/m5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p13    # Landroidx/compose/foundation/text/input/f;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p14    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p15    # Landroidx/compose/material/zn;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p16    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p17    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x413e
        key = -0x6ea0e2d4
        startOffset = 0x33b1
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/q;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/ui/text/v4;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;Z",
            "Landroidx/compose/foundation/text/input/c;",
            "IC",
            "Landroidx/compose/foundation/text/m5;",
            "Landroidx/compose/foundation/text/input/f;",
            "Landroidx/compose/ui/graphics/j5;",
            "Landroidx/compose/material/zn;",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/runtime/h0;",
            "III)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v0, p18

    .line 3
    move/from16 v1, p19

    .line 5
    move/from16 v2, p20

    .line 7
    const v3, -0x6ea0e2d4

    .line 10
    move-object/from16 v4, p17

    .line 12
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v4

    .line 16
    and-int/lit8 v5, v0, 0x6

    .line 18
    if-nez v5, :cond_1

    .line 20
    move-object/from16 v5, p0

    .line 22
    invoke-interface {v4, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 25
    move-result v8

    .line 26
    if-eqz v8, :cond_0

    .line 28
    const/4 v8, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v8, 0x2

    .line 31
    :goto_0
    or-int/2addr v8, v0

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move-object/from16 v5, p0

    .line 35
    move v8, v0

    .line 36
    :goto_1
    and-int/lit8 v9, v2, 0x2

    .line 38
    if-eqz v9, :cond_3

    .line 40
    or-int/lit8 v8, v8, 0x30

    .line 42
    :cond_2
    move-object/from16 v12, p1

    .line 44
    goto :goto_3

    .line 45
    :cond_3
    and-int/lit8 v12, v0, 0x30

    .line 47
    if-nez v12, :cond_2

    .line 49
    move-object/from16 v12, p1

    .line 51
    invoke-interface {v4, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 54
    move-result v13

    .line 55
    if-eqz v13, :cond_4

    .line 57
    const/16 v13, 0x20

    .line 59
    goto :goto_2

    .line 60
    :cond_4
    const/16 v13, 0x10

    .line 62
    :goto_2
    or-int/2addr v8, v13

    .line 63
    :goto_3
    and-int/lit8 v13, v2, 0x4

    .line 65
    if-eqz v13, :cond_6

    .line 67
    or-int/lit16 v8, v8, 0x180

    .line 69
    :cond_5
    move/from16 v6, p2

    .line 71
    goto :goto_5

    .line 72
    :cond_6
    and-int/lit16 v6, v0, 0x180

    .line 74
    if-nez v6, :cond_5

    .line 76
    move/from16 v6, p2

    .line 78
    invoke-interface {v4, v6}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 81
    move-result v16

    .line 82
    if-eqz v16, :cond_7

    .line 84
    const/16 v16, 0x100

    .line 86
    goto :goto_4

    .line 87
    :cond_7
    const/16 v16, 0x80

    .line 89
    :goto_4
    or-int v8, v8, v16

    .line 91
    :goto_5
    and-int/lit16 v7, v0, 0xc00

    .line 93
    const/16 v17, 0x800

    .line 95
    const/16 v18, 0x400

    .line 97
    if-nez v7, :cond_a

    .line 99
    and-int/lit8 v7, v2, 0x8

    .line 101
    if-nez v7, :cond_8

    .line 103
    move-object/from16 v7, p3

    .line 105
    invoke-interface {v4, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 108
    move-result v19

    .line 109
    if-eqz v19, :cond_9

    .line 111
    move/from16 v19, v17

    .line 113
    goto :goto_6

    .line 114
    :cond_8
    move-object/from16 v7, p3

    .line 116
    :cond_9
    move/from16 v19, v18

    .line 118
    :goto_6
    or-int v8, v8, v19

    .line 120
    goto :goto_7

    .line 121
    :cond_a
    move-object/from16 v7, p3

    .line 123
    :goto_7
    and-int/lit8 v19, v2, 0x10

    .line 125
    const/16 v20, 0x2000

    .line 127
    const/16 v21, 0x4000

    .line 129
    if-eqz v19, :cond_c

    .line 131
    or-int/lit16 v8, v8, 0x6000

    .line 133
    :cond_b
    move-object/from16 v10, p4

    .line 135
    goto :goto_9

    .line 136
    :cond_c
    and-int/lit16 v10, v0, 0x6000

    .line 138
    if-nez v10, :cond_b

    .line 140
    move-object/from16 v10, p4

    .line 142
    invoke-interface {v4, v10}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 145
    move-result v23

    .line 146
    if-eqz v23, :cond_d

    .line 148
    move/from16 v23, v21

    .line 150
    goto :goto_8

    .line 151
    :cond_d
    move/from16 v23, v20

    .line 153
    :goto_8
    or-int v8, v8, v23

    .line 155
    :goto_9
    and-int/lit8 v23, v2, 0x20

    .line 157
    const/high16 v24, 0x20000

    .line 159
    const/high16 v25, 0x10000

    .line 161
    const/high16 v26, 0x30000

    .line 163
    if-eqz v23, :cond_e

    .line 165
    or-int v8, v8, v26

    .line 167
    move-object/from16 v11, p5

    .line 169
    goto :goto_b

    .line 170
    :cond_e
    and-int v27, v0, v26

    .line 172
    move-object/from16 v11, p5

    .line 174
    if-nez v27, :cond_10

    .line 176
    invoke-interface {v4, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 179
    move-result v28

    .line 180
    if-eqz v28, :cond_f

    .line 182
    move/from16 v28, v24

    .line 184
    goto :goto_a

    .line 185
    :cond_f
    move/from16 v28, v25

    .line 187
    :goto_a
    or-int v8, v8, v28

    .line 189
    :cond_10
    :goto_b
    and-int/lit8 v28, v2, 0x40

    .line 191
    const/high16 v29, 0x80000

    .line 193
    const/high16 v30, 0x100000

    .line 195
    const/high16 v31, 0x180000

    .line 197
    if-eqz v28, :cond_11

    .line 199
    or-int v8, v8, v31

    .line 201
    move-object/from16 v14, p6

    .line 203
    goto :goto_d

    .line 204
    :cond_11
    and-int v32, v0, v31

    .line 206
    move-object/from16 v14, p6

    .line 208
    if-nez v32, :cond_13

    .line 210
    invoke-interface {v4, v14}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 213
    move-result v33

    .line 214
    if-eqz v33, :cond_12

    .line 216
    move/from16 v33, v30

    .line 218
    goto :goto_c

    .line 219
    :cond_12
    move/from16 v33, v29

    .line 221
    :goto_c
    or-int v8, v8, v33

    .line 223
    :cond_13
    :goto_d
    and-int/lit16 v15, v2, 0x80

    .line 225
    const/high16 v34, 0xc00000

    .line 227
    if-eqz v15, :cond_14

    .line 229
    or-int v8, v8, v34

    .line 231
    move-object/from16 v3, p7

    .line 233
    goto :goto_f

    .line 234
    :cond_14
    and-int v34, v0, v34

    .line 236
    move-object/from16 v3, p7

    .line 238
    if-nez v34, :cond_16

    .line 240
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 243
    move-result v34

    .line 244
    if-eqz v34, :cond_15

    .line 246
    const/high16 v34, 0x800000

    .line 248
    goto :goto_e

    .line 249
    :cond_15
    const/high16 v34, 0x400000

    .line 251
    :goto_e
    or-int v8, v8, v34

    .line 253
    :cond_16
    :goto_f
    and-int/lit16 v0, v2, 0x100

    .line 255
    const/high16 v34, 0x6000000

    .line 257
    if-eqz v0, :cond_18

    .line 259
    or-int v8, v8, v34

    .line 261
    :cond_17
    move/from16 v34, v0

    .line 263
    move/from16 v0, p8

    .line 265
    goto :goto_11

    .line 266
    :cond_18
    and-int v34, p18, v34

    .line 268
    if-nez v34, :cond_17

    .line 270
    move/from16 v34, v0

    .line 272
    move/from16 v0, p8

    .line 274
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 277
    move-result v35

    .line 278
    if-eqz v35, :cond_19

    .line 280
    const/high16 v35, 0x4000000

    .line 282
    goto :goto_10

    .line 283
    :cond_19
    const/high16 v35, 0x2000000

    .line 285
    :goto_10
    or-int v8, v8, v35

    .line 287
    :goto_11
    and-int/lit16 v0, v2, 0x200

    .line 289
    const/high16 v35, 0x30000000

    .line 291
    if-eqz v0, :cond_1b

    .line 293
    or-int v8, v8, v35

    .line 295
    :cond_1a
    move/from16 v35, v0

    .line 297
    move-object/from16 v0, p9

    .line 299
    goto :goto_13

    .line 300
    :cond_1b
    and-int v35, p18, v35

    .line 302
    if-nez v35, :cond_1a

    .line 304
    move/from16 v35, v0

    .line 306
    move-object/from16 v0, p9

    .line 308
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 311
    move-result v36

    .line 312
    if-eqz v36, :cond_1c

    .line 314
    const/high16 v36, 0x20000000

    .line 316
    goto :goto_12

    .line 317
    :cond_1c
    const/high16 v36, 0x10000000

    .line 319
    :goto_12
    or-int v8, v8, v36

    .line 321
    :goto_13
    and-int/lit8 v36, v1, 0x6

    .line 323
    if-nez v36, :cond_1f

    .line 325
    and-int/lit16 v0, v2, 0x400

    .line 327
    if-nez v0, :cond_1d

    .line 329
    move/from16 v0, p10

    .line 331
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 334
    move-result v36

    .line 335
    if-eqz v36, :cond_1e

    .line 337
    const/16 v16, 0x4

    .line 339
    goto :goto_14

    .line 340
    :cond_1d
    move/from16 v0, p10

    .line 342
    :cond_1e
    const/16 v16, 0x2

    .line 344
    :goto_14
    or-int v16, v1, v16

    .line 346
    goto :goto_15

    .line 347
    :cond_1f
    move/from16 v0, p10

    .line 349
    move/from16 v16, v1

    .line 351
    :goto_15
    and-int/lit16 v0, v2, 0x800

    .line 353
    if-eqz v0, :cond_20

    .line 355
    or-int/lit8 v16, v16, 0x30

    .line 357
    move/from16 v36, v0

    .line 359
    :goto_16
    move/from16 v0, v16

    .line 361
    goto :goto_18

    .line 362
    :cond_20
    and-int/lit8 v36, v1, 0x30

    .line 364
    if-nez v36, :cond_22

    .line 366
    move/from16 v36, v0

    .line 368
    move/from16 v0, p11

    .line 370
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->W(C)Z

    .line 373
    move-result v37

    .line 374
    if-eqz v37, :cond_21

    .line 376
    const/16 v27, 0x20

    .line 378
    goto :goto_17

    .line 379
    :cond_21
    const/16 v27, 0x10

    .line 381
    :goto_17
    or-int v16, v16, v27

    .line 383
    goto :goto_16

    .line 384
    :cond_22
    move/from16 v36, v0

    .line 386
    move/from16 v0, p11

    .line 388
    goto :goto_16

    .line 389
    :goto_18
    and-int/lit16 v3, v2, 0x1000

    .line 391
    if-eqz v3, :cond_23

    .line 393
    or-int/lit16 v0, v0, 0x180

    .line 395
    goto :goto_1b

    .line 396
    :cond_23
    move/from16 v16, v0

    .line 398
    and-int/lit16 v0, v1, 0x180

    .line 400
    if-nez v0, :cond_25

    .line 402
    move-object/from16 v0, p12

    .line 404
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 407
    move-result v22

    .line 408
    if-eqz v22, :cond_24

    .line 410
    const/16 v32, 0x100

    .line 412
    goto :goto_19

    .line 413
    :cond_24
    const/16 v32, 0x80

    .line 415
    :goto_19
    or-int v16, v16, v32

    .line 417
    :goto_1a
    move/from16 v0, v16

    .line 419
    goto :goto_1b

    .line 420
    :cond_25
    move-object/from16 v0, p12

    .line 422
    goto :goto_1a

    .line 423
    :goto_1b
    move/from16 v16, v3

    .line 425
    and-int/lit16 v3, v2, 0x2000

    .line 427
    if-eqz v3, :cond_26

    .line 429
    or-int/lit16 v0, v0, 0xc00

    .line 431
    move/from16 v17, v0

    .line 433
    move-object/from16 v0, p13

    .line 435
    goto :goto_1d

    .line 436
    :cond_26
    move/from16 v22, v0

    .line 438
    and-int/lit16 v0, v1, 0xc00

    .line 440
    if-nez v0, :cond_28

    .line 442
    move-object/from16 v0, p13

    .line 444
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 447
    move-result v27

    .line 448
    if-eqz v27, :cond_27

    .line 450
    goto :goto_1c

    .line 451
    :cond_27
    move/from16 v17, v18

    .line 453
    :goto_1c
    or-int v17, v22, v17

    .line 455
    goto :goto_1d

    .line 456
    :cond_28
    move-object/from16 v0, p13

    .line 458
    move/from16 v17, v22

    .line 460
    :goto_1d
    and-int/lit16 v0, v1, 0x6000

    .line 462
    if-nez v0, :cond_2b

    .line 464
    and-int/lit16 v0, v2, 0x4000

    .line 466
    if-nez v0, :cond_29

    .line 468
    move-object/from16 v0, p14

    .line 470
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 473
    move-result v18

    .line 474
    if-eqz v18, :cond_2a

    .line 476
    move/from16 v20, v21

    .line 478
    goto :goto_1e

    .line 479
    :cond_29
    move-object/from16 v0, p14

    .line 481
    :cond_2a
    :goto_1e
    or-int v17, v17, v20

    .line 483
    goto :goto_1f

    .line 484
    :cond_2b
    move-object/from16 v0, p14

    .line 486
    :goto_1f
    and-int v18, v1, v26

    .line 488
    const v20, 0x8000

    .line 491
    if-nez v18, :cond_2d

    .line 493
    and-int v18, v2, v20

    .line 495
    move-object/from16 v0, p15

    .line 497
    if-nez v18, :cond_2c

    .line 499
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 502
    move-result v18

    .line 503
    if-eqz v18, :cond_2c

    .line 505
    goto :goto_20

    .line 506
    :cond_2c
    move/from16 v24, v25

    .line 508
    :goto_20
    or-int v17, v17, v24

    .line 510
    goto :goto_21

    .line 511
    :cond_2d
    move-object/from16 v0, p15

    .line 513
    :goto_21
    and-int v53, v2, v25

    .line 515
    if-eqz v53, :cond_2e

    .line 517
    or-int v17, v17, v31

    .line 519
    move-object/from16 v5, p16

    .line 521
    goto :goto_22

    .line 522
    :cond_2e
    and-int v18, v1, v31

    .line 524
    move-object/from16 v5, p16

    .line 526
    if-nez v18, :cond_30

    .line 528
    invoke-interface {v4, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 531
    move-result v18

    .line 532
    if-eqz v18, :cond_2f

    .line 534
    move/from16 v29, v30

    .line 536
    :cond_2f
    or-int v17, v17, v29

    .line 538
    :cond_30
    :goto_22
    const v18, 0x12492493

    .line 541
    and-int v0, v8, v18

    .line 543
    const v1, 0x12492492

    .line 546
    if-ne v0, v1, :cond_32

    .line 548
    const v0, 0x92493

    .line 551
    and-int v0, v17, v0

    .line 553
    const v1, 0x92492

    .line 556
    if-eq v0, v1, :cond_31

    .line 558
    goto :goto_23

    .line 559
    :cond_31
    const/4 v0, 0x0

    .line 560
    goto :goto_24

    .line 561
    :cond_32
    :goto_23
    const/4 v0, 0x1

    .line 562
    :goto_24
    and-int/lit8 v1, v8, 0x1

    .line 564
    invoke-interface {v4, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 567
    move-result v0

    .line 568
    if-eqz v0, :cond_50

    .line 570
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->u0()V

    .line 573
    and-int/lit8 v0, p18, 0x1

    .line 575
    const/4 v1, 0x6

    .line 576
    const/4 v5, 0x0

    .line 577
    if-eqz v0, :cond_38

    .line 579
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->H()Z

    .line 582
    move-result v0

    .line 583
    if-eqz v0, :cond_33

    .line 585
    goto :goto_25

    .line 586
    :cond_33
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->E()V

    .line 589
    and-int/lit8 v0, v2, 0x8

    .line 591
    if-eqz v0, :cond_34

    .line 593
    and-int/lit16 v8, v8, -0x1c01

    .line 595
    :cond_34
    and-int/lit16 v0, v2, 0x400

    .line 597
    if-eqz v0, :cond_35

    .line 599
    and-int/lit8 v17, v17, -0xf

    .line 601
    :cond_35
    and-int/lit16 v0, v2, 0x4000

    .line 603
    if-eqz v0, :cond_36

    .line 605
    const v0, -0xe001

    .line 608
    and-int v17, v17, v0

    .line 610
    :cond_36
    and-int v0, v2, v20

    .line 612
    if-eqz v0, :cond_37

    .line 614
    const v0, -0x70001

    .line 617
    and-int v17, v17, v0

    .line 619
    :cond_37
    move-object/from16 v60, p7

    .line 621
    move/from16 v16, p10

    .line 623
    move-object/from16 v66, p14

    .line 625
    move-object/from16 v9, p15

    .line 627
    move-object/from16 v22, p16

    .line 629
    move-object v5, v4

    .line 630
    move-object v3, v7

    .line 631
    move-object/from16 v57, v10

    .line 633
    move-object v0, v12

    .line 634
    move-object/from16 v59, v14

    .line 636
    move/from16 v13, v17

    .line 638
    const/4 v1, 0x1

    .line 639
    move/from16 v4, p8

    .line 641
    move/from16 v17, p11

    .line 643
    move-object/from16 v10, p12

    .line 645
    move-object/from16 v7, p13

    .line 647
    move v12, v8

    .line 648
    move-object/from16 v8, p9

    .line 650
    goto/16 :goto_37

    .line 652
    :cond_38
    :goto_25
    if-eqz v9, :cond_39

    .line 654
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 656
    goto :goto_26

    .line 657
    :cond_39
    move-object v0, v12

    .line 658
    :goto_26
    if-eqz v13, :cond_3a

    .line 660
    const/16 v54, 0x1

    .line 662
    goto :goto_27

    .line 663
    :cond_3a
    move/from16 v54, v6

    .line 665
    :goto_27
    and-int/lit8 v6, v2, 0x8

    .line 667
    if-eqz v6, :cond_3b

    .line 669
    invoke-static {}, Landroidx/compose/material/hq;->A()Landroidx/compose/runtime/g6;

    .line 672
    move-result-object v6

    .line 673
    invoke-interface {v4, v6}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 676
    move-result-object v6

    .line 677
    check-cast v6, Landroidx/compose/ui/text/v4;

    .line 679
    and-int/lit16 v8, v8, -0x1c01

    .line 681
    move-object/from16 v55, v6

    .line 683
    :goto_28
    move/from16 v56, v8

    .line 685
    goto :goto_29

    .line 686
    :cond_3b
    move-object/from16 v55, v7

    .line 688
    goto :goto_28

    .line 689
    :goto_29
    if-eqz v19, :cond_3c

    .line 691
    move-object/from16 v57, v5

    .line 693
    goto :goto_2a

    .line 694
    :cond_3c
    move-object/from16 v57, v10

    .line 696
    :goto_2a
    if-eqz v23, :cond_3d

    .line 698
    move-object/from16 v58, v5

    .line 700
    goto :goto_2b

    .line 701
    :cond_3d
    move-object/from16 v58, v11

    .line 703
    :goto_2b
    if-eqz v28, :cond_3e

    .line 705
    move-object/from16 v59, v5

    .line 707
    goto :goto_2c

    .line 708
    :cond_3e
    move-object/from16 v59, v14

    .line 710
    :goto_2c
    if-eqz v15, :cond_3f

    .line 712
    move-object/from16 v60, v5

    .line 714
    goto :goto_2d

    .line 715
    :cond_3f
    move-object/from16 v60, p7

    .line 717
    :goto_2d
    if-eqz v34, :cond_40

    .line 719
    const/4 v6, 0x0

    .line 720
    move/from16 v61, v6

    .line 722
    goto :goto_2e

    .line 723
    :cond_40
    move/from16 v61, p8

    .line 725
    :goto_2e
    if-eqz v35, :cond_41

    .line 727
    move-object/from16 v62, v5

    .line 729
    goto :goto_2f

    .line 730
    :cond_41
    move-object/from16 v62, p9

    .line 732
    :goto_2f
    and-int/lit16 v6, v2, 0x400

    .line 734
    if-eqz v6, :cond_42

    .line 736
    sget-object v6, Landroidx/compose/foundation/text/input/u;->b:Landroidx/compose/foundation/text/input/u$a;

    .line 738
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 741
    invoke-static {}, Landroidx/compose/foundation/text/input/u;->b()I

    .line 744
    move-result v6

    .line 745
    and-int/lit8 v17, v17, -0xf

    .line 747
    move/from16 v63, v6

    .line 749
    goto :goto_30

    .line 750
    :cond_42
    move/from16 v63, p10

    .line 752
    :goto_30
    if-eqz v36, :cond_43

    .line 754
    const/16 v6, 0x2022

    .line 756
    move/from16 v64, v6

    .line 758
    goto :goto_31

    .line 759
    :cond_43
    move/from16 v64, p11

    .line 761
    :goto_31
    if-eqz v16, :cond_44

    .line 763
    sget-object v6, Landroidx/compose/material/ii;->a:Landroidx/compose/foundation/text/m5;

    .line 765
    move-object/from16 v65, v6

    .line 767
    goto :goto_32

    .line 768
    :cond_44
    move-object/from16 v65, p12

    .line 770
    :goto_32
    if-eqz v3, :cond_45

    .line 772
    move-object v3, v5

    .line 773
    goto :goto_33

    .line 774
    :cond_45
    move-object/from16 v3, p13

    .line 776
    :goto_33
    and-int/lit16 v6, v2, 0x4000

    .line 778
    if-eqz v6, :cond_46

    .line 780
    sget-object v6, Landroidx/compose/material/ko;->a:Landroidx/compose/material/ko;

    .line 782
    invoke-virtual {v6, v4, v1}, Landroidx/compose/material/ko;->x(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 785
    move-result-object v6

    .line 786
    const v7, -0xe001

    .line 789
    and-int v17, v17, v7

    .line 791
    move-object/from16 v66, v6

    .line 793
    :goto_34
    move/from16 v67, v17

    .line 795
    goto :goto_35

    .line 796
    :cond_46
    move-object/from16 v66, p14

    .line 798
    goto :goto_34

    .line 799
    :goto_35
    and-int v6, v2, v20

    .line 801
    if-eqz v6, :cond_47

    .line 803
    move-object/from16 v47, v4

    .line 805
    sget-object v4, Landroidx/compose/material/ko;->a:Landroidx/compose/material/ko;

    .line 807
    const/16 v48, 0x0

    .line 809
    const/16 v49, 0x0

    .line 811
    move-object v7, v5

    .line 812
    const-wide/16 v5, 0x0

    .line 814
    move-object v9, v7

    .line 815
    const-wide/16 v7, 0x0

    .line 817
    move-object v11, v9

    .line 818
    const-wide/16 v9, 0x0

    .line 820
    move-object v13, v11

    .line 821
    const-wide/16 v11, 0x0

    .line 823
    move-object v15, v13

    .line 824
    const-wide/16 v13, 0x0

    .line 826
    move-object/from16 v17, v15

    .line 828
    const-wide/16 v15, 0x0

    .line 830
    move-object/from16 v19, v17

    .line 832
    const-wide/16 v17, 0x0

    .line 834
    move-object/from16 v21, v19

    .line 836
    const-wide/16 v19, 0x0

    .line 838
    move-object/from16 v23, v21

    .line 840
    const-wide/16 v21, 0x0

    .line 842
    move-object/from16 v25, v23

    .line 844
    const-wide/16 v23, 0x0

    .line 846
    move-object/from16 v27, v25

    .line 848
    const-wide/16 v25, 0x0

    .line 850
    move-object/from16 v29, v27

    .line 852
    const-wide/16 v27, 0x0

    .line 854
    move-object/from16 v31, v29

    .line 856
    const-wide/16 v29, 0x0

    .line 858
    move-object/from16 v33, v31

    .line 860
    const-wide/16 v31, 0x0

    .line 862
    move-object/from16 v35, v33

    .line 864
    const-wide/16 v33, 0x0

    .line 866
    move-object/from16 v37, v35

    .line 868
    const-wide/16 v35, 0x0

    .line 870
    move-object/from16 v39, v37

    .line 872
    const-wide/16 v37, 0x0

    .line 874
    move-object/from16 v41, v39

    .line 876
    const-wide/16 v39, 0x0

    .line 878
    move-object/from16 v43, v41

    .line 880
    const-wide/16 v41, 0x0

    .line 882
    move-object/from16 v45, v43

    .line 884
    const-wide/16 v43, 0x0

    .line 886
    move-object/from16 v50, v45

    .line 888
    const-wide/16 v45, 0x0

    .line 890
    move-object/from16 v51, v50

    .line 892
    const/16 v50, 0x30

    .line 894
    move-object/from16 v68, v51

    .line 896
    const v51, 0x1fffff

    .line 899
    const/4 v1, 0x1

    .line 900
    invoke-virtual/range {v4 .. v51}, Landroidx/compose/material/ko;->D(JJJJJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/h0;IIII)Landroidx/compose/material/zn;

    .line 903
    move-result-object v4

    .line 904
    move-object/from16 v5, v47

    .line 906
    const v6, -0x70001

    .line 909
    and-int v6, v67, v6

    .line 911
    move/from16 v17, v6

    .line 913
    goto :goto_36

    .line 914
    :cond_47
    move-object v5, v4

    .line 915
    const/4 v1, 0x1

    .line 916
    move-object/from16 v4, p15

    .line 918
    move/from16 v17, v67

    .line 920
    :goto_36
    if-eqz v53, :cond_48

    .line 922
    move-object v7, v3

    .line 923
    move-object v9, v4

    .line 924
    move/from16 v13, v17

    .line 926
    move/from16 v6, v54

    .line 928
    move-object/from16 v3, v55

    .line 930
    move/from16 v12, v56

    .line 932
    move-object/from16 v11, v58

    .line 934
    move/from16 v4, v61

    .line 936
    move-object/from16 v8, v62

    .line 938
    move/from16 v16, v63

    .line 940
    move/from16 v17, v64

    .line 942
    move-object/from16 v10, v65

    .line 944
    const/16 v22, 0x0

    .line 946
    goto :goto_37

    .line 947
    :cond_48
    move-object/from16 v22, p16

    .line 949
    move-object v7, v3

    .line 950
    move-object v9, v4

    .line 951
    move/from16 v13, v17

    .line 953
    move/from16 v6, v54

    .line 955
    move-object/from16 v3, v55

    .line 957
    move/from16 v12, v56

    .line 959
    move-object/from16 v11, v58

    .line 961
    move/from16 v4, v61

    .line 963
    move-object/from16 v8, v62

    .line 965
    move/from16 v16, v63

    .line 967
    move/from16 v17, v64

    .line 969
    move-object/from16 v10, v65

    .line 971
    :goto_37
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->i0()V

    .line 974
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 977
    move-result v14

    .line 978
    if-eqz v14, :cond_49

    .line 980
    const-string v14, "androidx.compose.material.OutlinedSecureTextField (SecureTextField.kt:243)"

    .line 982
    const v15, -0x6ea0e2d4

    .line 985
    invoke-static {v15, v12, v13, v14}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 988
    :cond_49
    if-nez v22, :cond_4b

    .line 990
    const v14, 0xb93024f

    .line 993
    invoke-interface {v5, v14}, Landroidx/compose/runtime/h0;->N(I)V

    .line 996
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 999
    move-result-object v14

    .line 1000
    sget-object v15, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 1002
    invoke-virtual {v15}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 1005
    move-result-object v15

    .line 1006
    if-ne v14, v15, :cond_4a

    .line 1008
    invoke-static {}, Landroidx/compose/foundation/interaction/i;->a()Landroidx/compose/foundation/interaction/j;

    .line 1011
    move-result-object v14

    .line 1012
    invoke-interface {v5, v14}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 1015
    :cond_4a
    check-cast v14, Landroidx/compose/foundation/interaction/j;

    .line 1017
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->J()V

    .line 1020
    goto :goto_38

    .line 1021
    :cond_4b
    const v14, -0x49f30278

    .line 1024
    invoke-interface {v5, v14}, Landroidx/compose/runtime/h0;->N(I)V

    .line 1027
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->J()V

    .line 1030
    move-object/from16 v14, v22

    .line 1032
    :goto_38
    const v15, -0x49f2ec06

    .line 1035
    invoke-interface {v5, v15}, Landroidx/compose/runtime/h0;->N(I)V

    .line 1038
    invoke-virtual {v3}, Landroidx/compose/ui/text/v4;->t()J

    .line 1041
    move-result-wide v18

    .line 1042
    const-wide/16 v20, 0x10

    .line 1044
    cmp-long v15, v18, v20

    .line 1046
    if-eqz v15, :cond_4c

    .line 1048
    :goto_39
    move-wide/from16 v24, v18

    .line 1050
    goto :goto_3a

    .line 1051
    :cond_4c
    shr-int/lit8 v15, v12, 0x6

    .line 1053
    and-int/lit8 v15, v15, 0xe

    .line 1055
    shr-int/lit8 v18, v13, 0xc

    .line 1057
    and-int/lit8 v18, v18, 0x70

    .line 1059
    or-int v15, v15, v18

    .line 1061
    invoke-interface {v9, v6, v5, v15}, Landroidx/compose/material/zn;->c(ZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 1064
    move-result-object v15

    .line 1065
    invoke-interface {v15}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 1068
    move-result-object v15

    .line 1069
    check-cast v15, Landroidx/compose/ui/graphics/h2;

    .line 1071
    invoke-virtual {v15}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 1074
    move-result-wide v18

    .line 1075
    goto :goto_39

    .line 1076
    :goto_3a
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->J()V

    .line 1079
    new-instance v23, Landroidx/compose/ui/text/v4;

    .line 1081
    const/16 v51, 0x0

    .line 1083
    const/16 v52, 0x0

    .line 1085
    const-wide/16 v26, 0x0

    .line 1087
    const/16 v28, 0x0

    .line 1089
    const/16 v29, 0x0

    .line 1091
    const/16 v30, 0x0

    .line 1093
    const/16 v31, 0x0

    .line 1095
    const/16 v32, 0x0

    .line 1097
    const-wide/16 v33, 0x0

    .line 1099
    const/16 v35, 0x0

    .line 1101
    const/16 v36, 0x0

    .line 1103
    const/16 v37, 0x0

    .line 1105
    const-wide/16 v38, 0x0

    .line 1107
    const/16 v40, 0x0

    .line 1109
    const/16 v41, 0x0

    .line 1111
    const/16 v42, 0x0

    .line 1113
    const/16 v43, 0x0

    .line 1115
    const/16 v44, 0x0

    .line 1117
    const-wide/16 v45, 0x0

    .line 1119
    const/16 v47, 0x0

    .line 1121
    const/16 v48, 0x0

    .line 1123
    const/16 v49, 0x0

    .line 1125
    const/16 v50, 0x0

    .line 1127
    const v53, 0xfffffe

    .line 1130
    const/16 v54, 0x0

    .line 1132
    invoke-direct/range {v23 .. v54}, Landroidx/compose/ui/text/v4;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 1135
    move-object/from16 v15, v23

    .line 1137
    invoke-virtual {v3, v15}, Landroidx/compose/ui/text/v4;->e0(Landroidx/compose/ui/text/v4;)Landroidx/compose/ui/text/v4;

    .line 1140
    move-result-object v15

    .line 1141
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 1144
    move-result-object v1

    .line 1145
    invoke-interface {v5, v1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 1148
    move-result-object v1

    .line 1149
    check-cast v1, Landroidx/compose/ui/unit/e;

    .line 1151
    if-eqz v57, :cond_4e

    .line 1153
    const v2, 0xb9a4a6d

    .line 1156
    invoke-interface {v5, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 1159
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 1161
    move-object/from16 p12, v3

    .line 1163
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 1166
    move-result-object v3

    .line 1167
    sget-object v19, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 1169
    move/from16 p3, v6

    .line 1171
    invoke-virtual/range {v19 .. v19}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 1174
    move-result-object v6

    .line 1175
    if-ne v3, v6, :cond_4d

    .line 1177
    new-instance v3, Landroidx/compose/material/ei;

    .line 1179
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 1182
    invoke-interface {v5, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 1185
    :cond_4d
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 1187
    const/4 v6, 0x1

    .line 1188
    invoke-static {v2, v6, v3}, Landroidx/compose/ui/semantics/y;->e(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 1191
    move-result-object v2

    .line 1192
    move-object/from16 p4, v2

    .line 1194
    invoke-static {}, Landroidx/compose/material/uf;->M()J

    .line 1197
    move-result-wide v2

    .line 1198
    invoke-interface {v1, v2, v3}, Landroidx/compose/ui/unit/o;->H(J)F

    .line 1201
    move-result v1

    .line 1202
    const/4 v2, 0x0

    .line 1203
    const/4 v3, 0x0

    .line 1204
    const/4 v6, 0x0

    .line 1205
    const/16 v18, 0xd

    .line 1207
    const/16 v19, 0x0

    .line 1209
    move/from16 p6, v1

    .line 1211
    move/from16 p7, v2

    .line 1213
    move/from16 p8, v3

    .line 1215
    move/from16 p5, v6

    .line 1217
    move/from16 p9, v18

    .line 1219
    move-object/from16 p10, v19

    .line 1221
    invoke-static/range {p4 .. p10}, Landroidx/compose/foundation/layout/d8;->w(Landroidx/compose/ui/g0;FFFFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 1224
    move-result-object v1

    .line 1225
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->J()V

    .line 1228
    goto :goto_3b

    .line 1229
    :cond_4e
    move-object/from16 p12, v3

    .line 1231
    move/from16 p3, v6

    .line 1233
    const v1, 0xba02bbe

    .line 1236
    invoke-interface {v5, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 1239
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->J()V

    .line 1242
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 1244
    :goto_3b
    invoke-interface {v0, v1}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 1247
    move-result-object v1

    .line 1248
    sget-object v2, Landroidx/compose/material/xk;->b:Landroidx/compose/material/xk$a;

    .line 1250
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1253
    invoke-static {}, Landroidx/compose/material/xk;->c()I

    .line 1256
    move-result v2

    .line 1257
    const/4 v3, 0x6

    .line 1258
    invoke-static {v2, v5, v3}, Landroidx/compose/material/yk;->a(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 1261
    move-result-object v2

    .line 1262
    invoke-static {v1, v4, v2}, Landroidx/compose/material/yo;->l(Landroidx/compose/ui/g0;ZLjava/lang/String;)Landroidx/compose/ui/g0;

    .line 1265
    move-result-object v1

    .line 1266
    sget-object v2, Landroidx/compose/material/ko;->a:Landroidx/compose/material/ko;

    .line 1268
    invoke-virtual {v2}, Landroidx/compose/material/ko;->w()F

    .line 1271
    move-result v3

    .line 1272
    invoke-virtual {v2}, Landroidx/compose/material/ko;->v()F

    .line 1275
    move-result v2

    .line 1276
    invoke-static {v1, v3, v2}, Landroidx/compose/foundation/layout/u9;->a(Landroidx/compose/ui/g0;FF)Landroidx/compose/ui/g0;

    .line 1279
    move-result-object v1

    .line 1280
    move-object v2, v14

    .line 1281
    new-instance v14, Landroidx/compose/ui/graphics/l5;

    .line 1283
    shr-int/lit8 v3, v12, 0x18

    .line 1285
    and-int/lit8 v3, v3, 0xe

    .line 1287
    shr-int/lit8 v6, v13, 0xc

    .line 1289
    and-int/lit8 v6, v6, 0x70

    .line 1291
    or-int/2addr v3, v6

    .line 1292
    invoke-interface {v9, v4, v5, v3}, Landroidx/compose/material/zn;->i(ZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 1295
    move-result-object v3

    .line 1296
    invoke-interface {v3}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 1299
    move-result-object v3

    .line 1300
    check-cast v3, Landroidx/compose/ui/graphics/h2;

    .line 1302
    move-object/from16 v23, v0

    .line 1304
    move-object/from16 p13, v1

    .line 1306
    invoke-virtual {v3}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 1309
    move-result-wide v0

    .line 1310
    const/4 v3, 0x0

    .line 1311
    invoke-direct {v14, v0, v1, v3}, Landroidx/compose/ui/graphics/l5;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 1314
    new-instance v0, Landroidx/compose/material/ii$a;

    .line 1316
    move-object/from16 p2, p0

    .line 1318
    move-object/from16 p1, v0

    .line 1320
    move-object/from16 p4, v2

    .line 1322
    move/from16 p5, v4

    .line 1324
    move-object/from16 p11, v9

    .line 1326
    move-object/from16 p7, v11

    .line 1328
    move-object/from16 p6, v57

    .line 1330
    move-object/from16 p8, v59

    .line 1332
    move-object/from16 p9, v60

    .line 1334
    move-object/from16 p10, v66

    .line 1336
    invoke-direct/range {p1 .. p11}, Landroidx/compose/material/ii$a;-><init>(Landroidx/compose/foundation/text/input/q;ZLandroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;)V

    .line 1339
    move/from16 v6, p3

    .line 1341
    move/from16 v61, p5

    .line 1343
    move-object/from16 v58, p7

    .line 1345
    move-object/from16 v0, p11

    .line 1347
    move-object v9, v15

    .line 1348
    move-object/from16 v15, p1

    .line 1350
    and-int/lit16 v1, v12, 0x38e

    .line 1352
    shr-int/lit8 v3, v12, 0xf

    .line 1354
    const v4, 0xe000

    .line 1357
    and-int/2addr v3, v4

    .line 1358
    or-int/2addr v1, v3

    .line 1359
    shl-int/lit8 v3, v13, 0xc

    .line 1361
    const/high16 v4, 0x380000

    .line 1363
    and-int/2addr v4, v3

    .line 1364
    or-int/2addr v1, v4

    .line 1365
    const/high16 v4, 0x1c00000

    .line 1367
    and-int/2addr v3, v4

    .line 1368
    or-int v19, v1, v3

    .line 1370
    const/4 v3, 0x6

    .line 1371
    shl-int/lit8 v1, v13, 0x6

    .line 1373
    and-int/lit16 v1, v1, 0x1f80

    .line 1375
    move-object v11, v7

    .line 1376
    const/4 v7, 0x0

    .line 1377
    const/4 v12, 0x0

    .line 1378
    const/16 v21, 0x108

    .line 1380
    move-object/from16 v4, p0

    .line 1382
    move/from16 v20, v1

    .line 1384
    move-object v13, v2

    .line 1385
    move-object/from16 v18, v5

    .line 1387
    move-object/from16 v5, p13

    .line 1389
    invoke-static/range {v4 .. v21}, Landroidx/compose/foundation/text/v;->i(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZZLandroidx/compose/foundation/text/input/c;Landroidx/compose/ui/text/v4;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/x1;Landroidx/compose/foundation/text/input/o;ICLandroidx/compose/runtime/h0;III)V

    .line 1392
    move-object/from16 v47, v18

    .line 1394
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 1397
    move-result v1

    .line 1398
    if-eqz v1, :cond_4f

    .line 1400
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 1403
    :cond_4f
    move-object/from16 v4, p12

    .line 1405
    move v3, v6

    .line 1406
    move-object v13, v10

    .line 1407
    move-object v14, v11

    .line 1408
    move/from16 v11, v16

    .line 1410
    move/from16 v12, v17

    .line 1412
    move-object/from16 v17, v22

    .line 1414
    move-object/from16 v2, v23

    .line 1416
    move-object/from16 v5, v57

    .line 1418
    move-object/from16 v6, v58

    .line 1420
    move-object/from16 v7, v59

    .line 1422
    move/from16 v9, v61

    .line 1424
    move-object/from16 v15, v66

    .line 1426
    move-object/from16 v16, v0

    .line 1428
    move-object v10, v8

    .line 1429
    move-object/from16 v8, v60

    .line 1431
    goto :goto_3c

    .line 1432
    :cond_50
    move-object/from16 v47, v4

    .line 1434
    invoke-interface/range {v47 .. v47}, Landroidx/compose/runtime/h0;->E()V

    .line 1437
    move-object/from16 v8, p7

    .line 1439
    move/from16 v9, p8

    .line 1441
    move-object/from16 v13, p12

    .line 1443
    move-object/from16 v15, p14

    .line 1445
    move-object/from16 v16, p15

    .line 1447
    move-object/from16 v17, p16

    .line 1449
    move v3, v6

    .line 1450
    move-object v4, v7

    .line 1451
    move-object v5, v10

    .line 1452
    move-object v6, v11

    .line 1453
    move-object v2, v12

    .line 1454
    move-object v7, v14

    .line 1455
    move-object/from16 v10, p9

    .line 1457
    move/from16 v11, p10

    .line 1459
    move/from16 v12, p11

    .line 1461
    move-object/from16 v14, p13

    .line 1463
    :goto_3c
    invoke-interface/range {v47 .. v47}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 1466
    move-result-object v21

    .line 1467
    if-eqz v21, :cond_51

    .line 1469
    new-instance v0, Landroidx/compose/material/fi;

    .line 1471
    move-object/from16 v1, p0

    .line 1473
    move/from16 v18, p18

    .line 1475
    move/from16 v19, p19

    .line 1477
    move/from16 v20, p20

    .line 1479
    invoke-direct/range {v0 .. v20}, Landroidx/compose/material/fi;-><init>(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Landroidx/compose/foundation/interaction/j;III)V

    .line 1482
    move-object/from16 v1, v21

    .line 1484
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 1486
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 1489
    :cond_51
    return-void
.end method

.method private static final e(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private static final f(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Landroidx/compose/foundation/interaction/j;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 22

    .prologue
    .line 1
    or-int/lit8 v0, p17, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v19

    .line 7
    invoke-static/range {p18 .. p18}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v20

    .line 11
    move-object/from16 v1, p0

    .line 13
    move-object/from16 v2, p1

    .line 15
    move/from16 v3, p2

    .line 17
    move-object/from16 v4, p3

    .line 19
    move-object/from16 v5, p4

    .line 21
    move-object/from16 v6, p5

    .line 23
    move-object/from16 v7, p6

    .line 25
    move-object/from16 v8, p7

    .line 27
    move/from16 v9, p8

    .line 29
    move-object/from16 v10, p9

    .line 31
    move/from16 v11, p10

    .line 33
    move/from16 v12, p11

    .line 35
    move-object/from16 v13, p12

    .line 37
    move-object/from16 v14, p13

    .line 39
    move-object/from16 v15, p14

    .line 41
    move-object/from16 v16, p15

    .line 43
    move-object/from16 v17, p16

    .line 45
    move/from16 v21, p19

    .line 47
    move-object/from16 v18, p20

    .line 49
    invoke-static/range {v1 .. v21}, Landroidx/compose/material/ii;->d(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V

    .line 52
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 54
    return-object v0
.end method

.method public static final g(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V
    .locals 69
    .param p0    # Landroidx/compose/foundation/text/input/q;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/foundation/text/input/c;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p12    # Landroidx/compose/foundation/text/m5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p13    # Landroidx/compose/foundation/text/input/f;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p14    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p15    # Landroidx/compose/material/zn;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p16    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p17    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2316
        key = -0x1267fdd6
        startOffset = 0x182f
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/q;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/ui/text/v4;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;Z",
            "Landroidx/compose/foundation/text/input/c;",
            "IC",
            "Landroidx/compose/foundation/text/m5;",
            "Landroidx/compose/foundation/text/input/f;",
            "Landroidx/compose/ui/graphics/j5;",
            "Landroidx/compose/material/zn;",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/runtime/h0;",
            "III)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v0, p18

    .line 3
    move/from16 v1, p19

    .line 5
    move/from16 v2, p20

    .line 7
    const v3, -0x1267fdd6

    .line 10
    move-object/from16 v4, p17

    .line 12
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v4

    .line 16
    and-int/lit8 v5, v0, 0x6

    .line 18
    if-nez v5, :cond_1

    .line 20
    move-object/from16 v5, p0

    .line 22
    invoke-interface {v4, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 25
    move-result v8

    .line 26
    if-eqz v8, :cond_0

    .line 28
    const/4 v8, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v8, 0x2

    .line 31
    :goto_0
    or-int/2addr v8, v0

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move-object/from16 v5, p0

    .line 35
    move v8, v0

    .line 36
    :goto_1
    and-int/lit8 v9, v2, 0x2

    .line 38
    if-eqz v9, :cond_3

    .line 40
    or-int/lit8 v8, v8, 0x30

    .line 42
    :cond_2
    move-object/from16 v12, p1

    .line 44
    goto :goto_3

    .line 45
    :cond_3
    and-int/lit8 v12, v0, 0x30

    .line 47
    if-nez v12, :cond_2

    .line 49
    move-object/from16 v12, p1

    .line 51
    invoke-interface {v4, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 54
    move-result v13

    .line 55
    if-eqz v13, :cond_4

    .line 57
    const/16 v13, 0x20

    .line 59
    goto :goto_2

    .line 60
    :cond_4
    const/16 v13, 0x10

    .line 62
    :goto_2
    or-int/2addr v8, v13

    .line 63
    :goto_3
    and-int/lit8 v13, v2, 0x4

    .line 65
    if-eqz v13, :cond_6

    .line 67
    or-int/lit16 v8, v8, 0x180

    .line 69
    :cond_5
    move/from16 v6, p2

    .line 71
    goto :goto_5

    .line 72
    :cond_6
    and-int/lit16 v6, v0, 0x180

    .line 74
    if-nez v6, :cond_5

    .line 76
    move/from16 v6, p2

    .line 78
    invoke-interface {v4, v6}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 81
    move-result v16

    .line 82
    if-eqz v16, :cond_7

    .line 84
    const/16 v16, 0x100

    .line 86
    goto :goto_4

    .line 87
    :cond_7
    const/16 v16, 0x80

    .line 89
    :goto_4
    or-int v8, v8, v16

    .line 91
    :goto_5
    and-int/lit16 v7, v0, 0xc00

    .line 93
    const/16 v17, 0x800

    .line 95
    const/16 v18, 0x400

    .line 97
    if-nez v7, :cond_a

    .line 99
    and-int/lit8 v7, v2, 0x8

    .line 101
    if-nez v7, :cond_8

    .line 103
    move-object/from16 v7, p3

    .line 105
    invoke-interface {v4, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 108
    move-result v19

    .line 109
    if-eqz v19, :cond_9

    .line 111
    move/from16 v19, v17

    .line 113
    goto :goto_6

    .line 114
    :cond_8
    move-object/from16 v7, p3

    .line 116
    :cond_9
    move/from16 v19, v18

    .line 118
    :goto_6
    or-int v8, v8, v19

    .line 120
    goto :goto_7

    .line 121
    :cond_a
    move-object/from16 v7, p3

    .line 123
    :goto_7
    and-int/lit8 v19, v2, 0x10

    .line 125
    const/16 v20, 0x2000

    .line 127
    const/16 v21, 0x4000

    .line 129
    if-eqz v19, :cond_c

    .line 131
    or-int/lit16 v8, v8, 0x6000

    .line 133
    :cond_b
    move-object/from16 v10, p4

    .line 135
    goto :goto_9

    .line 136
    :cond_c
    and-int/lit16 v10, v0, 0x6000

    .line 138
    if-nez v10, :cond_b

    .line 140
    move-object/from16 v10, p4

    .line 142
    invoke-interface {v4, v10}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 145
    move-result v23

    .line 146
    if-eqz v23, :cond_d

    .line 148
    move/from16 v23, v21

    .line 150
    goto :goto_8

    .line 151
    :cond_d
    move/from16 v23, v20

    .line 153
    :goto_8
    or-int v8, v8, v23

    .line 155
    :goto_9
    and-int/lit8 v23, v2, 0x20

    .line 157
    const/high16 v24, 0x20000

    .line 159
    const/high16 v25, 0x10000

    .line 161
    const/high16 v26, 0x30000

    .line 163
    if-eqz v23, :cond_e

    .line 165
    or-int v8, v8, v26

    .line 167
    move-object/from16 v11, p5

    .line 169
    goto :goto_b

    .line 170
    :cond_e
    and-int v27, v0, v26

    .line 172
    move-object/from16 v11, p5

    .line 174
    if-nez v27, :cond_10

    .line 176
    invoke-interface {v4, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 179
    move-result v28

    .line 180
    if-eqz v28, :cond_f

    .line 182
    move/from16 v28, v24

    .line 184
    goto :goto_a

    .line 185
    :cond_f
    move/from16 v28, v25

    .line 187
    :goto_a
    or-int v8, v8, v28

    .line 189
    :cond_10
    :goto_b
    and-int/lit8 v28, v2, 0x40

    .line 191
    const/high16 v29, 0x80000

    .line 193
    const/high16 v30, 0x100000

    .line 195
    const/high16 v31, 0x180000

    .line 197
    if-eqz v28, :cond_11

    .line 199
    or-int v8, v8, v31

    .line 201
    move-object/from16 v14, p6

    .line 203
    goto :goto_d

    .line 204
    :cond_11
    and-int v32, v0, v31

    .line 206
    move-object/from16 v14, p6

    .line 208
    if-nez v32, :cond_13

    .line 210
    invoke-interface {v4, v14}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 213
    move-result v33

    .line 214
    if-eqz v33, :cond_12

    .line 216
    move/from16 v33, v30

    .line 218
    goto :goto_c

    .line 219
    :cond_12
    move/from16 v33, v29

    .line 221
    :goto_c
    or-int v8, v8, v33

    .line 223
    :cond_13
    :goto_d
    and-int/lit16 v15, v2, 0x80

    .line 225
    const/high16 v34, 0xc00000

    .line 227
    if-eqz v15, :cond_14

    .line 229
    or-int v8, v8, v34

    .line 231
    move-object/from16 v3, p7

    .line 233
    goto :goto_f

    .line 234
    :cond_14
    and-int v34, v0, v34

    .line 236
    move-object/from16 v3, p7

    .line 238
    if-nez v34, :cond_16

    .line 240
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 243
    move-result v34

    .line 244
    if-eqz v34, :cond_15

    .line 246
    const/high16 v34, 0x800000

    .line 248
    goto :goto_e

    .line 249
    :cond_15
    const/high16 v34, 0x400000

    .line 251
    :goto_e
    or-int v8, v8, v34

    .line 253
    :cond_16
    :goto_f
    and-int/lit16 v0, v2, 0x100

    .line 255
    const/high16 v34, 0x6000000

    .line 257
    if-eqz v0, :cond_18

    .line 259
    or-int v8, v8, v34

    .line 261
    :cond_17
    move/from16 v34, v0

    .line 263
    move/from16 v0, p8

    .line 265
    goto :goto_11

    .line 266
    :cond_18
    and-int v34, p18, v34

    .line 268
    if-nez v34, :cond_17

    .line 270
    move/from16 v34, v0

    .line 272
    move/from16 v0, p8

    .line 274
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 277
    move-result v35

    .line 278
    if-eqz v35, :cond_19

    .line 280
    const/high16 v35, 0x4000000

    .line 282
    goto :goto_10

    .line 283
    :cond_19
    const/high16 v35, 0x2000000

    .line 285
    :goto_10
    or-int v8, v8, v35

    .line 287
    :goto_11
    and-int/lit16 v0, v2, 0x200

    .line 289
    const/high16 v35, 0x30000000

    .line 291
    if-eqz v0, :cond_1b

    .line 293
    or-int v8, v8, v35

    .line 295
    :cond_1a
    move/from16 v35, v0

    .line 297
    move-object/from16 v0, p9

    .line 299
    goto :goto_13

    .line 300
    :cond_1b
    and-int v35, p18, v35

    .line 302
    if-nez v35, :cond_1a

    .line 304
    move/from16 v35, v0

    .line 306
    move-object/from16 v0, p9

    .line 308
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 311
    move-result v36

    .line 312
    if-eqz v36, :cond_1c

    .line 314
    const/high16 v36, 0x20000000

    .line 316
    goto :goto_12

    .line 317
    :cond_1c
    const/high16 v36, 0x10000000

    .line 319
    :goto_12
    or-int v8, v8, v36

    .line 321
    :goto_13
    and-int/lit8 v36, v1, 0x6

    .line 323
    if-nez v36, :cond_1f

    .line 325
    and-int/lit16 v0, v2, 0x400

    .line 327
    if-nez v0, :cond_1d

    .line 329
    move/from16 v0, p10

    .line 331
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 334
    move-result v36

    .line 335
    if-eqz v36, :cond_1e

    .line 337
    const/16 v16, 0x4

    .line 339
    goto :goto_14

    .line 340
    :cond_1d
    move/from16 v0, p10

    .line 342
    :cond_1e
    const/16 v16, 0x2

    .line 344
    :goto_14
    or-int v16, v1, v16

    .line 346
    goto :goto_15

    .line 347
    :cond_1f
    move/from16 v0, p10

    .line 349
    move/from16 v16, v1

    .line 351
    :goto_15
    and-int/lit16 v0, v2, 0x800

    .line 353
    if-eqz v0, :cond_20

    .line 355
    or-int/lit8 v16, v16, 0x30

    .line 357
    move/from16 v36, v0

    .line 359
    :goto_16
    move/from16 v0, v16

    .line 361
    goto :goto_18

    .line 362
    :cond_20
    and-int/lit8 v36, v1, 0x30

    .line 364
    if-nez v36, :cond_22

    .line 366
    move/from16 v36, v0

    .line 368
    move/from16 v0, p11

    .line 370
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->W(C)Z

    .line 373
    move-result v37

    .line 374
    if-eqz v37, :cond_21

    .line 376
    const/16 v27, 0x20

    .line 378
    goto :goto_17

    .line 379
    :cond_21
    const/16 v27, 0x10

    .line 381
    :goto_17
    or-int v16, v16, v27

    .line 383
    goto :goto_16

    .line 384
    :cond_22
    move/from16 v36, v0

    .line 386
    move/from16 v0, p11

    .line 388
    goto :goto_16

    .line 389
    :goto_18
    and-int/lit16 v3, v2, 0x1000

    .line 391
    if-eqz v3, :cond_23

    .line 393
    or-int/lit16 v0, v0, 0x180

    .line 395
    goto :goto_1b

    .line 396
    :cond_23
    move/from16 v16, v0

    .line 398
    and-int/lit16 v0, v1, 0x180

    .line 400
    if-nez v0, :cond_25

    .line 402
    move-object/from16 v0, p12

    .line 404
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 407
    move-result v22

    .line 408
    if-eqz v22, :cond_24

    .line 410
    const/16 v32, 0x100

    .line 412
    goto :goto_19

    .line 413
    :cond_24
    const/16 v32, 0x80

    .line 415
    :goto_19
    or-int v16, v16, v32

    .line 417
    :goto_1a
    move/from16 v0, v16

    .line 419
    goto :goto_1b

    .line 420
    :cond_25
    move-object/from16 v0, p12

    .line 422
    goto :goto_1a

    .line 423
    :goto_1b
    move/from16 v16, v3

    .line 425
    and-int/lit16 v3, v2, 0x2000

    .line 427
    if-eqz v3, :cond_26

    .line 429
    or-int/lit16 v0, v0, 0xc00

    .line 431
    move/from16 v17, v0

    .line 433
    move-object/from16 v0, p13

    .line 435
    goto :goto_1d

    .line 436
    :cond_26
    move/from16 v22, v0

    .line 438
    and-int/lit16 v0, v1, 0xc00

    .line 440
    if-nez v0, :cond_28

    .line 442
    move-object/from16 v0, p13

    .line 444
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 447
    move-result v27

    .line 448
    if-eqz v27, :cond_27

    .line 450
    goto :goto_1c

    .line 451
    :cond_27
    move/from16 v17, v18

    .line 453
    :goto_1c
    or-int v17, v22, v17

    .line 455
    goto :goto_1d

    .line 456
    :cond_28
    move-object/from16 v0, p13

    .line 458
    move/from16 v17, v22

    .line 460
    :goto_1d
    and-int/lit16 v0, v1, 0x6000

    .line 462
    if-nez v0, :cond_2b

    .line 464
    and-int/lit16 v0, v2, 0x4000

    .line 466
    if-nez v0, :cond_29

    .line 468
    move-object/from16 v0, p14

    .line 470
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 473
    move-result v18

    .line 474
    if-eqz v18, :cond_2a

    .line 476
    move/from16 v20, v21

    .line 478
    goto :goto_1e

    .line 479
    :cond_29
    move-object/from16 v0, p14

    .line 481
    :cond_2a
    :goto_1e
    or-int v17, v17, v20

    .line 483
    goto :goto_1f

    .line 484
    :cond_2b
    move-object/from16 v0, p14

    .line 486
    :goto_1f
    and-int v18, v1, v26

    .line 488
    const v20, 0x8000

    .line 491
    if-nez v18, :cond_2d

    .line 493
    and-int v18, v2, v20

    .line 495
    move-object/from16 v0, p15

    .line 497
    if-nez v18, :cond_2c

    .line 499
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 502
    move-result v18

    .line 503
    if-eqz v18, :cond_2c

    .line 505
    goto :goto_20

    .line 506
    :cond_2c
    move/from16 v24, v25

    .line 508
    :goto_20
    or-int v17, v17, v24

    .line 510
    goto :goto_21

    .line 511
    :cond_2d
    move-object/from16 v0, p15

    .line 513
    :goto_21
    and-int v53, v2, v25

    .line 515
    if-eqz v53, :cond_2e

    .line 517
    or-int v17, v17, v31

    .line 519
    move-object/from16 v5, p16

    .line 521
    goto :goto_22

    .line 522
    :cond_2e
    and-int v18, v1, v31

    .line 524
    move-object/from16 v5, p16

    .line 526
    if-nez v18, :cond_30

    .line 528
    invoke-interface {v4, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 531
    move-result v18

    .line 532
    if-eqz v18, :cond_2f

    .line 534
    move/from16 v29, v30

    .line 536
    :cond_2f
    or-int v17, v17, v29

    .line 538
    :cond_30
    :goto_22
    const v18, 0x12492493

    .line 541
    and-int v0, v8, v18

    .line 543
    const v1, 0x12492492

    .line 546
    const/16 v18, 0x1

    .line 548
    if-ne v0, v1, :cond_32

    .line 550
    const v0, 0x92493

    .line 553
    and-int v0, v17, v0

    .line 555
    const v1, 0x92492

    .line 558
    if-eq v0, v1, :cond_31

    .line 560
    goto :goto_23

    .line 561
    :cond_31
    const/4 v0, 0x0

    .line 562
    goto :goto_24

    .line 563
    :cond_32
    :goto_23
    move/from16 v0, v18

    .line 565
    :goto_24
    and-int/lit8 v1, v8, 0x1

    .line 567
    invoke-interface {v4, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 570
    move-result v0

    .line 571
    if-eqz v0, :cond_4e

    .line 573
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->u0()V

    .line 576
    and-int/lit8 v0, p18, 0x1

    .line 578
    const/4 v1, 0x6

    .line 579
    const/4 v5, 0x0

    .line 580
    if-eqz v0, :cond_38

    .line 582
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->H()Z

    .line 585
    move-result v0

    .line 586
    if-eqz v0, :cond_33

    .line 588
    goto :goto_25

    .line 589
    :cond_33
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->E()V

    .line 592
    and-int/lit8 v0, v2, 0x8

    .line 594
    if-eqz v0, :cond_34

    .line 596
    and-int/lit16 v8, v8, -0x1c01

    .line 598
    :cond_34
    and-int/lit16 v0, v2, 0x400

    .line 600
    if-eqz v0, :cond_35

    .line 602
    and-int/lit8 v17, v17, -0xf

    .line 604
    :cond_35
    and-int/lit16 v0, v2, 0x4000

    .line 606
    if-eqz v0, :cond_36

    .line 608
    const v0, -0xe001

    .line 611
    and-int v17, v17, v0

    .line 613
    :cond_36
    and-int v0, v2, v20

    .line 615
    if-eqz v0, :cond_37

    .line 617
    const v0, -0x70001

    .line 620
    and-int v17, v17, v0

    .line 622
    :cond_37
    move-object/from16 v60, p7

    .line 624
    move/from16 v61, p8

    .line 626
    move/from16 v16, p10

    .line 628
    move-object/from16 v3, p13

    .line 630
    move-object/from16 v66, p14

    .line 632
    move-object/from16 v22, p16

    .line 634
    move-object v5, v4

    .line 635
    move-object v0, v7

    .line 636
    move v7, v8

    .line 637
    move-object/from16 v57, v10

    .line 639
    move-object/from16 v59, v14

    .line 641
    move/from16 v9, v17

    .line 643
    move-object/from16 v8, p9

    .line 645
    move/from16 v17, p11

    .line 647
    move-object/from16 v10, p12

    .line 649
    move-object/from16 v4, p15

    .line 651
    goto/16 :goto_37

    .line 653
    :cond_38
    :goto_25
    if-eqz v9, :cond_39

    .line 655
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 657
    goto :goto_26

    .line 658
    :cond_39
    move-object v0, v12

    .line 659
    :goto_26
    if-eqz v13, :cond_3a

    .line 661
    move/from16 v54, v18

    .line 663
    goto :goto_27

    .line 664
    :cond_3a
    move/from16 v54, v6

    .line 666
    :goto_27
    and-int/lit8 v6, v2, 0x8

    .line 668
    if-eqz v6, :cond_3b

    .line 670
    invoke-static {}, Landroidx/compose/material/hq;->A()Landroidx/compose/runtime/g6;

    .line 673
    move-result-object v6

    .line 674
    invoke-interface {v4, v6}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 677
    move-result-object v6

    .line 678
    check-cast v6, Landroidx/compose/ui/text/v4;

    .line 680
    and-int/lit16 v8, v8, -0x1c01

    .line 682
    move-object/from16 v55, v6

    .line 684
    :goto_28
    move/from16 v56, v8

    .line 686
    goto :goto_29

    .line 687
    :cond_3b
    move-object/from16 v55, v7

    .line 689
    goto :goto_28

    .line 690
    :goto_29
    if-eqz v19, :cond_3c

    .line 692
    move-object/from16 v57, v5

    .line 694
    goto :goto_2a

    .line 695
    :cond_3c
    move-object/from16 v57, v10

    .line 697
    :goto_2a
    if-eqz v23, :cond_3d

    .line 699
    move-object/from16 v58, v5

    .line 701
    goto :goto_2b

    .line 702
    :cond_3d
    move-object/from16 v58, v11

    .line 704
    :goto_2b
    if-eqz v28, :cond_3e

    .line 706
    move-object/from16 v59, v5

    .line 708
    goto :goto_2c

    .line 709
    :cond_3e
    move-object/from16 v59, v14

    .line 711
    :goto_2c
    if-eqz v15, :cond_3f

    .line 713
    move-object/from16 v60, v5

    .line 715
    goto :goto_2d

    .line 716
    :cond_3f
    move-object/from16 v60, p7

    .line 718
    :goto_2d
    if-eqz v34, :cond_40

    .line 720
    const/4 v6, 0x0

    .line 721
    move/from16 v61, v6

    .line 723
    goto :goto_2e

    .line 724
    :cond_40
    move/from16 v61, p8

    .line 726
    :goto_2e
    if-eqz v35, :cond_41

    .line 728
    move-object/from16 v62, v5

    .line 730
    goto :goto_2f

    .line 731
    :cond_41
    move-object/from16 v62, p9

    .line 733
    :goto_2f
    and-int/lit16 v6, v2, 0x400

    .line 735
    if-eqz v6, :cond_42

    .line 737
    sget-object v6, Landroidx/compose/foundation/text/input/u;->b:Landroidx/compose/foundation/text/input/u$a;

    .line 739
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 742
    invoke-static {}, Landroidx/compose/foundation/text/input/u;->b()I

    .line 745
    move-result v6

    .line 746
    and-int/lit8 v17, v17, -0xf

    .line 748
    move/from16 v63, v6

    .line 750
    goto :goto_30

    .line 751
    :cond_42
    move/from16 v63, p10

    .line 753
    :goto_30
    if-eqz v36, :cond_43

    .line 755
    const/16 v6, 0x2022

    .line 757
    move/from16 v64, v6

    .line 759
    goto :goto_31

    .line 760
    :cond_43
    move/from16 v64, p11

    .line 762
    :goto_31
    if-eqz v16, :cond_44

    .line 764
    sget-object v6, Landroidx/compose/material/ii;->a:Landroidx/compose/foundation/text/m5;

    .line 766
    move-object/from16 v65, v6

    .line 768
    goto :goto_32

    .line 769
    :cond_44
    move-object/from16 v65, p12

    .line 771
    :goto_32
    if-eqz v3, :cond_45

    .line 773
    move-object v3, v5

    .line 774
    goto :goto_33

    .line 775
    :cond_45
    move-object/from16 v3, p13

    .line 777
    :goto_33
    and-int/lit16 v6, v2, 0x4000

    .line 779
    if-eqz v6, :cond_46

    .line 781
    sget-object v6, Landroidx/compose/material/ko;->a:Landroidx/compose/material/ko;

    .line 783
    invoke-virtual {v6, v4, v1}, Landroidx/compose/material/ko;->y(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 786
    move-result-object v6

    .line 787
    const v7, -0xe001

    .line 790
    and-int v17, v17, v7

    .line 792
    move-object/from16 v66, v6

    .line 794
    :goto_34
    move/from16 v67, v17

    .line 796
    goto :goto_35

    .line 797
    :cond_46
    move-object/from16 v66, p14

    .line 799
    goto :goto_34

    .line 800
    :goto_35
    and-int v6, v2, v20

    .line 802
    if-eqz v6, :cond_47

    .line 804
    move-object/from16 v47, v4

    .line 806
    sget-object v4, Landroidx/compose/material/ko;->a:Landroidx/compose/material/ko;

    .line 808
    const/16 v48, 0x0

    .line 810
    const/16 v49, 0x0

    .line 812
    move-object v7, v5

    .line 813
    const-wide/16 v5, 0x0

    .line 815
    move-object v9, v7

    .line 816
    const-wide/16 v7, 0x0

    .line 818
    move-object v11, v9

    .line 819
    const-wide/16 v9, 0x0

    .line 821
    move-object v13, v11

    .line 822
    const-wide/16 v11, 0x0

    .line 824
    move-object v15, v13

    .line 825
    const-wide/16 v13, 0x0

    .line 827
    move-object/from16 v17, v15

    .line 829
    const-wide/16 v15, 0x0

    .line 831
    move-object/from16 v19, v17

    .line 833
    const-wide/16 v17, 0x0

    .line 835
    move-object/from16 v21, v19

    .line 837
    const-wide/16 v19, 0x0

    .line 839
    move-object/from16 v23, v21

    .line 841
    const-wide/16 v21, 0x0

    .line 843
    move-object/from16 v25, v23

    .line 845
    const-wide/16 v23, 0x0

    .line 847
    move-object/from16 v27, v25

    .line 849
    const-wide/16 v25, 0x0

    .line 851
    move-object/from16 v29, v27

    .line 853
    const-wide/16 v27, 0x0

    .line 855
    move-object/from16 v31, v29

    .line 857
    const-wide/16 v29, 0x0

    .line 859
    move-object/from16 v33, v31

    .line 861
    const-wide/16 v31, 0x0

    .line 863
    move-object/from16 v35, v33

    .line 865
    const-wide/16 v33, 0x0

    .line 867
    move-object/from16 v37, v35

    .line 869
    const-wide/16 v35, 0x0

    .line 871
    move-object/from16 v39, v37

    .line 873
    const-wide/16 v37, 0x0

    .line 875
    move-object/from16 v41, v39

    .line 877
    const-wide/16 v39, 0x0

    .line 879
    move-object/from16 v43, v41

    .line 881
    const-wide/16 v41, 0x0

    .line 883
    move-object/from16 v45, v43

    .line 885
    const-wide/16 v43, 0x0

    .line 887
    move-object/from16 v50, v45

    .line 889
    const-wide/16 v45, 0x0

    .line 891
    move-object/from16 v51, v50

    .line 893
    const/16 v50, 0x30

    .line 895
    move-object/from16 v68, v51

    .line 897
    const v51, 0x1fffff

    .line 900
    invoke-virtual/range {v4 .. v51}, Landroidx/compose/material/ko;->G(JJJJJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/h0;IIII)Landroidx/compose/material/zn;

    .line 903
    move-result-object v4

    .line 904
    move-object/from16 v5, v47

    .line 906
    const v6, -0x70001

    .line 909
    and-int v6, v67, v6

    .line 911
    move/from16 v17, v6

    .line 913
    goto :goto_36

    .line 914
    :cond_47
    move-object v5, v4

    .line 915
    move-object/from16 v4, p15

    .line 917
    move/from16 v17, v67

    .line 919
    :goto_36
    if-eqz v53, :cond_48

    .line 921
    move-object v12, v0

    .line 922
    move/from16 v9, v17

    .line 924
    move/from16 v6, v54

    .line 926
    move-object/from16 v0, v55

    .line 928
    move/from16 v7, v56

    .line 930
    move-object/from16 v11, v58

    .line 932
    move-object/from16 v8, v62

    .line 934
    move/from16 v16, v63

    .line 936
    move/from16 v17, v64

    .line 938
    move-object/from16 v10, v65

    .line 940
    const/16 v22, 0x0

    .line 942
    goto :goto_37

    .line 943
    :cond_48
    move-object/from16 v22, p16

    .line 945
    move-object v12, v0

    .line 946
    move/from16 v9, v17

    .line 948
    move/from16 v6, v54

    .line 950
    move-object/from16 v0, v55

    .line 952
    move/from16 v7, v56

    .line 954
    move-object/from16 v11, v58

    .line 956
    move-object/from16 v8, v62

    .line 958
    move/from16 v16, v63

    .line 960
    move/from16 v17, v64

    .line 962
    move-object/from16 v10, v65

    .line 964
    :goto_37
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->i0()V

    .line 967
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 970
    move-result v13

    .line 971
    if-eqz v13, :cond_49

    .line 973
    const-string v13, "androidx.compose.material.SecureTextField (SecureTextField.kt:121)"

    .line 975
    const v14, -0x1267fdd6

    .line 978
    invoke-static {v14, v7, v9, v13}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 981
    :cond_49
    if-nez v22, :cond_4b

    .line 983
    const v13, 0xc72b791

    .line 986
    invoke-interface {v5, v13}, Landroidx/compose/runtime/h0;->N(I)V

    .line 989
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 992
    move-result-object v13

    .line 993
    sget-object v14, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 995
    invoke-virtual {v14}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 998
    move-result-object v14

    .line 999
    if-ne v13, v14, :cond_4a

    .line 1001
    invoke-static {}, Landroidx/compose/foundation/interaction/i;->a()Landroidx/compose/foundation/interaction/j;

    .line 1004
    move-result-object v13

    .line 1005
    invoke-interface {v5, v13}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 1008
    :cond_4a
    check-cast v13, Landroidx/compose/foundation/interaction/j;

    .line 1010
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->J()V

    .line 1013
    goto :goto_38

    .line 1014
    :cond_4b
    const v13, -0x185f67fa

    .line 1017
    invoke-interface {v5, v13}, Landroidx/compose/runtime/h0;->N(I)V

    .line 1020
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->J()V

    .line 1023
    move-object/from16 v13, v22

    .line 1025
    :goto_38
    const v14, -0x185f5188

    .line 1028
    invoke-interface {v5, v14}, Landroidx/compose/runtime/h0;->N(I)V

    .line 1031
    invoke-virtual {v0}, Landroidx/compose/ui/text/v4;->t()J

    .line 1034
    move-result-wide v14

    .line 1035
    const-wide/16 v18, 0x10

    .line 1037
    cmp-long v18, v14, v18

    .line 1039
    if-eqz v18, :cond_4c

    .line 1041
    :goto_39
    move-wide/from16 v24, v14

    .line 1043
    goto :goto_3a

    .line 1044
    :cond_4c
    shr-int/lit8 v14, v7, 0x6

    .line 1046
    and-int/lit8 v14, v14, 0xe

    .line 1048
    shr-int/lit8 v15, v9, 0xc

    .line 1050
    and-int/lit8 v15, v15, 0x70

    .line 1052
    or-int/2addr v14, v15

    .line 1053
    invoke-interface {v4, v6, v5, v14}, Landroidx/compose/material/zn;->c(ZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 1056
    move-result-object v14

    .line 1057
    invoke-interface {v14}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 1060
    move-result-object v14

    .line 1061
    check-cast v14, Landroidx/compose/ui/graphics/h2;

    .line 1063
    invoke-virtual {v14}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 1066
    move-result-wide v14

    .line 1067
    goto :goto_39

    .line 1068
    :goto_3a
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->J()V

    .line 1071
    new-instance v23, Landroidx/compose/ui/text/v4;

    .line 1073
    const/16 v51, 0x0

    .line 1075
    const/16 v52, 0x0

    .line 1077
    const-wide/16 v26, 0x0

    .line 1079
    const/16 v28, 0x0

    .line 1081
    const/16 v29, 0x0

    .line 1083
    const/16 v30, 0x0

    .line 1085
    const/16 v31, 0x0

    .line 1087
    const/16 v32, 0x0

    .line 1089
    const-wide/16 v33, 0x0

    .line 1091
    const/16 v35, 0x0

    .line 1093
    const/16 v36, 0x0

    .line 1095
    const/16 v37, 0x0

    .line 1097
    const-wide/16 v38, 0x0

    .line 1099
    const/16 v40, 0x0

    .line 1101
    const/16 v41, 0x0

    .line 1103
    const/16 v42, 0x0

    .line 1105
    const/16 v43, 0x0

    .line 1107
    const/16 v44, 0x0

    .line 1109
    const-wide/16 v45, 0x0

    .line 1111
    const/16 v47, 0x0

    .line 1113
    const/16 v48, 0x0

    .line 1115
    const/16 v49, 0x0

    .line 1117
    const/16 v50, 0x0

    .line 1119
    const v53, 0xfffffe

    .line 1122
    const/16 v54, 0x0

    .line 1124
    invoke-direct/range {v23 .. v54}, Landroidx/compose/ui/text/v4;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 1127
    move-object/from16 v14, v23

    .line 1129
    invoke-virtual {v0, v14}, Landroidx/compose/ui/text/v4;->e0(Landroidx/compose/ui/text/v4;)Landroidx/compose/ui/text/v4;

    .line 1132
    move-result-object v14

    .line 1133
    sget-object v15, Landroidx/compose/material/ko;->a:Landroidx/compose/material/ko;

    .line 1135
    const/16 v18, 0x0

    .line 1137
    const/16 v19, 0x0

    .line 1139
    const/16 v20, 0x30

    .line 1141
    const/16 v21, 0x0

    .line 1143
    move-object/from16 p6, v4

    .line 1145
    move/from16 p3, v6

    .line 1147
    move-object/from16 p2, v12

    .line 1149
    move-object/from16 p5, v13

    .line 1151
    move-object/from16 p1, v15

    .line 1153
    move/from16 p7, v18

    .line 1155
    move/from16 p8, v19

    .line 1157
    move/from16 p9, v20

    .line 1159
    move-object/from16 p10, v21

    .line 1161
    move/from16 p4, v61

    .line 1163
    invoke-static/range {p1 .. p10}, Landroidx/compose/material/ko;->B(Landroidx/compose/material/ko;Landroidx/compose/ui/g0;ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material/zn;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 1166
    move-result-object v4

    .line 1167
    move-object/from16 v23, p2

    .line 1169
    move/from16 v54, p3

    .line 1171
    move/from16 v12, p4

    .line 1173
    move-object/from16 v6, p6

    .line 1175
    sget-object v18, Landroidx/compose/material/xk;->b:Landroidx/compose/material/xk$a;

    .line 1177
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1180
    move-object/from16 p12, v0

    .line 1182
    invoke-static {}, Landroidx/compose/material/xk;->c()I

    .line 1185
    move-result v0

    .line 1186
    invoke-static {v0, v5, v1}, Landroidx/compose/material/yk;->a(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 1189
    move-result-object v0

    .line 1190
    invoke-static {v4, v12, v0}, Landroidx/compose/material/yo;->l(Landroidx/compose/ui/g0;ZLjava/lang/String;)Landroidx/compose/ui/g0;

    .line 1193
    move-result-object v0

    .line 1194
    invoke-virtual {v15}, Landroidx/compose/material/ko;->w()F

    .line 1197
    move-result v4

    .line 1198
    invoke-virtual {v15}, Landroidx/compose/material/ko;->v()F

    .line 1201
    move-result v15

    .line 1202
    invoke-static {v0, v4, v15}, Landroidx/compose/foundation/layout/u9;->a(Landroidx/compose/ui/g0;FF)Landroidx/compose/ui/g0;

    .line 1205
    move-result-object v0

    .line 1206
    move v4, v9

    .line 1207
    move-object v9, v14

    .line 1208
    new-instance v14, Landroidx/compose/ui/graphics/l5;

    .line 1210
    shr-int/lit8 v15, v7, 0x18

    .line 1212
    and-int/lit8 v15, v15, 0xe

    .line 1214
    shr-int/lit8 v18, v4, 0xc

    .line 1216
    and-int/lit8 v18, v18, 0x70

    .line 1218
    or-int v15, v15, v18

    .line 1220
    invoke-interface {v6, v12, v5, v15}, Landroidx/compose/material/zn;->i(ZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 1223
    move-result-object v15

    .line 1224
    invoke-interface {v15}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 1227
    move-result-object v15

    .line 1228
    check-cast v15, Landroidx/compose/ui/graphics/h2;

    .line 1230
    move/from16 p17, v1

    .line 1232
    invoke-virtual {v15}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 1235
    move-result-wide v1

    .line 1236
    const/4 v15, 0x0

    .line 1237
    invoke-direct {v14, v1, v2, v15}, Landroidx/compose/ui/graphics/l5;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 1240
    new-instance v15, Landroidx/compose/material/ii$b;

    .line 1242
    move-object/from16 p2, p0

    .line 1244
    move-object/from16 p11, v6

    .line 1246
    move-object/from16 p7, v11

    .line 1248
    move/from16 p5, v12

    .line 1250
    move-object/from16 p4, v13

    .line 1252
    move-object/from16 p1, v15

    .line 1254
    move/from16 p3, v54

    .line 1256
    move-object/from16 p6, v57

    .line 1258
    move-object/from16 p8, v59

    .line 1260
    move-object/from16 p9, v60

    .line 1262
    move-object/from16 p10, v66

    .line 1264
    invoke-direct/range {p1 .. p11}, Landroidx/compose/material/ii$b;-><init>(Landroidx/compose/foundation/text/input/q;ZLandroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;)V

    .line 1267
    move/from16 v61, p5

    .line 1269
    move-object/from16 v58, p7

    .line 1271
    move-object/from16 v1, p11

    .line 1273
    and-int/lit16 v2, v7, 0x38e

    .line 1275
    shr-int/lit8 v6, v7, 0xf

    .line 1277
    const v7, 0xe000

    .line 1280
    and-int/2addr v6, v7

    .line 1281
    or-int/2addr v2, v6

    .line 1282
    shl-int/lit8 v6, v4, 0xc

    .line 1284
    const/high16 v7, 0x380000

    .line 1286
    and-int/2addr v7, v6

    .line 1287
    or-int/2addr v2, v7

    .line 1288
    const/high16 v7, 0x1c00000

    .line 1290
    and-int/2addr v6, v7

    .line 1291
    or-int v19, v2, v6

    .line 1293
    shl-int/lit8 v2, v4, 0x6

    .line 1295
    and-int/lit16 v2, v2, 0x1f80

    .line 1297
    const/4 v7, 0x0

    .line 1298
    const/4 v12, 0x0

    .line 1299
    const/16 v21, 0x108

    .line 1301
    move-object/from16 v4, p0

    .line 1303
    move/from16 v20, v2

    .line 1305
    move-object v11, v3

    .line 1306
    move-object/from16 v18, v5

    .line 1308
    move/from16 v6, v54

    .line 1310
    move-object v5, v0

    .line 1311
    invoke-static/range {v4 .. v21}, Landroidx/compose/foundation/text/v;->i(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZZLandroidx/compose/foundation/text/input/c;Landroidx/compose/ui/text/v4;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/x1;Landroidx/compose/foundation/text/input/o;ICLandroidx/compose/runtime/h0;III)V

    .line 1314
    move-object/from16 v47, v18

    .line 1316
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 1319
    move-result v0

    .line 1320
    if-eqz v0, :cond_4d

    .line 1322
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 1325
    :cond_4d
    move-object/from16 v4, p12

    .line 1327
    move-object v13, v10

    .line 1328
    move-object v14, v11

    .line 1329
    move/from16 v11, v16

    .line 1331
    move/from16 v12, v17

    .line 1333
    move-object/from16 v17, v22

    .line 1335
    move-object/from16 v2, v23

    .line 1337
    move/from16 v3, v54

    .line 1339
    move-object/from16 v5, v57

    .line 1341
    move-object/from16 v6, v58

    .line 1343
    move-object/from16 v7, v59

    .line 1345
    move/from16 v9, v61

    .line 1347
    move-object/from16 v15, v66

    .line 1349
    move-object/from16 v16, v1

    .line 1351
    move-object v10, v8

    .line 1352
    move-object/from16 v8, v60

    .line 1354
    goto :goto_3b

    .line 1355
    :cond_4e
    move-object/from16 v47, v4

    .line 1357
    invoke-interface/range {v47 .. v47}, Landroidx/compose/runtime/h0;->E()V

    .line 1360
    move-object/from16 v8, p7

    .line 1362
    move/from16 v9, p8

    .line 1364
    move-object/from16 v13, p12

    .line 1366
    move-object/from16 v15, p14

    .line 1368
    move-object/from16 v16, p15

    .line 1370
    move-object/from16 v17, p16

    .line 1372
    move v3, v6

    .line 1373
    move-object v4, v7

    .line 1374
    move-object v5, v10

    .line 1375
    move-object v6, v11

    .line 1376
    move-object v2, v12

    .line 1377
    move-object v7, v14

    .line 1378
    move-object/from16 v10, p9

    .line 1380
    move/from16 v11, p10

    .line 1382
    move/from16 v12, p11

    .line 1384
    move-object/from16 v14, p13

    .line 1386
    :goto_3b
    invoke-interface/range {v47 .. v47}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 1389
    move-result-object v21

    .line 1390
    if-eqz v21, :cond_4f

    .line 1392
    new-instance v0, Landroidx/compose/material/di;

    .line 1394
    move-object/from16 v1, p0

    .line 1396
    move/from16 v18, p18

    .line 1398
    move/from16 v19, p19

    .line 1400
    move/from16 v20, p20

    .line 1402
    invoke-direct/range {v0 .. v20}, Landroidx/compose/material/di;-><init>(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Landroidx/compose/foundation/interaction/j;III)V

    .line 1405
    move-object/from16 v1, v21

    .line 1407
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 1409
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 1412
    :cond_4f
    return-void
.end method

.method private static final h(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Landroidx/compose/foundation/interaction/j;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 22

    .prologue
    .line 1
    or-int/lit8 v0, p17, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v19

    .line 7
    invoke-static/range {p18 .. p18}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v20

    .line 11
    move-object/from16 v1, p0

    .line 13
    move-object/from16 v2, p1

    .line 15
    move/from16 v3, p2

    .line 17
    move-object/from16 v4, p3

    .line 19
    move-object/from16 v5, p4

    .line 21
    move-object/from16 v6, p5

    .line 23
    move-object/from16 v7, p6

    .line 25
    move-object/from16 v8, p7

    .line 27
    move/from16 v9, p8

    .line 29
    move-object/from16 v10, p9

    .line 31
    move/from16 v11, p10

    .line 33
    move/from16 v12, p11

    .line 35
    move-object/from16 v13, p12

    .line 37
    move-object/from16 v14, p13

    .line 39
    move-object/from16 v15, p14

    .line 41
    move-object/from16 v16, p15

    .line 43
    move-object/from16 v17, p16

    .line 45
    move/from16 v21, p19

    .line 47
    move-object/from16 v18, p20

    .line 49
    invoke-static/range {v1 .. v21}, Landroidx/compose/material/ii;->g(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V

    .line 52
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 54
    return-object v0
.end method
