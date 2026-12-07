.class public final Landroidx/compose/material3/dw;
.super Ljava/lang/Object;
.source "SecureTextField.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSecureTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SecureTextField.kt\nandroidx/compose/material3/SecureTextFieldKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,394:1\n75#2:395\n75#2:404\n1282#3,6:396\n1282#3,6:405\n646#4:402\n635#4:403\n646#4:411\n635#4:412\n*S KotlinDebug\n*F\n+ 1 SecureTextField.kt\nandroidx/compose/material3/SecureTextFieldKt\n*L\n131#1:395\n296#1:404\n158#1:396,6\n318#1:405,6\n161#1:402\n161#1:403\n321#1:411\n321#1:412\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u001a\u008f\u0003\u00101\u001a\u00020\u000c2\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082 \u0008\u0002\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000c\u0018\u00010\n\u00a2\u0006\u0002\u0008\r\u00a2\u0006\u0002\u0008\u000e2\u0015\u0008\u0002\u0010\u0011\u001a\u000f\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u0010\u00a2\u0006\u0002\u0008\r2\u0015\u0008\u0002\u0010\u0012\u001a\u000f\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u0010\u00a2\u0006\u0002\u0008\r2\u0015\u0008\u0002\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u0010\u00a2\u0006\u0002\u0008\r2\u0015\u0008\u0002\u0010\u0014\u001a\u000f\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u0010\u00a2\u0006\u0002\u0008\r2\u0015\u0008\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u0010\u00a2\u0006\u0002\u0008\r2\u0015\u0008\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u0010\u00a2\u0006\u0002\u0008\r2\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u00042\n\u0008\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0008\u0008\u0002\u0010\u001b\u001a\u00020\u001a2\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u001c2\u0008\u0008\u0002\u0010\u001f\u001a\u00020\u001e2\n\u0008\u0002\u0010!\u001a\u0004\u0018\u00010 28\u0008\u0002\u0010(\u001a2\u0012\u0004\u0012\u00020#\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010$0\u0010\u00a2\u0006\u000c\u0008%\u0012\u0008\u0008&\u0012\u0004\u0008\u0008(\'\u0012\u0004\u0012\u00020\u000c\u0018\u00010\"\u00a2\u0006\u0002\u0008\u000e2\u0008\u0008\u0002\u0010*\u001a\u00020)2\u0008\u0008\u0002\u0010,\u001a\u00020+2\u0008\u0008\u0002\u0010.\u001a\u00020-2\n\u0008\u0002\u00100\u001a\u0004\u0018\u00010/H\u0007\u00a2\u0006\u0004\u00081\u00102\u001a\u008f\u0003\u00103\u001a\u00020\u000c2\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082 \u0008\u0002\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000c\u0018\u00010\n\u00a2\u0006\u0002\u0008\r\u00a2\u0006\u0002\u0008\u000e2\u0015\u0008\u0002\u0010\u0011\u001a\u000f\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u0010\u00a2\u0006\u0002\u0008\r2\u0015\u0008\u0002\u0010\u0012\u001a\u000f\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u0010\u00a2\u0006\u0002\u0008\r2\u0015\u0008\u0002\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u0010\u00a2\u0006\u0002\u0008\r2\u0015\u0008\u0002\u0010\u0014\u001a\u000f\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u0010\u00a2\u0006\u0002\u0008\r2\u0015\u0008\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u0010\u00a2\u0006\u0002\u0008\r2\u0015\u0008\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u0010\u00a2\u0006\u0002\u0008\r2\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u00042\n\u0008\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0008\u0008\u0002\u0010\u001b\u001a\u00020\u001a2\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u001c2\u0008\u0008\u0002\u0010\u001f\u001a\u00020\u001e2\n\u0008\u0002\u0010!\u001a\u0004\u0018\u00010 28\u0008\u0002\u0010(\u001a2\u0012\u0004\u0012\u00020#\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010$0\u0010\u00a2\u0006\u000c\u0008%\u0012\u0008\u0008&\u0012\u0004\u0008\u0008(\'\u0012\u0004\u0012\u00020\u000c\u0018\u00010\"\u00a2\u0006\u0002\u0008\u000e2\u0008\u0008\u0002\u0010*\u001a\u00020)2\u0008\u0008\u0002\u0010,\u001a\u00020+2\u0008\u0008\u0002\u0010.\u001a\u00020-2\n\u0008\u0002\u00100\u001a\u0004\u0018\u00010/H\u0007\u00a2\u0006\u0004\u00083\u00102\"\u0014\u00106\u001a\u00020\u001e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00084\u00105\"\u0014\u00109\u001a\u00020\u001c8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00087\u00108\u00a8\u0006:"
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
        "Landroidx/compose/material3/v40;",
        "labelPosition",
        "Lkotlin/Function1;",
        "Landroidx/compose/material3/w40;",
        "",
        "Landroidx/compose/runtime/q;",
        "Lkotlin/ExtensionFunctionType;",
        "label",
        "Lkotlin/Function0;",
        "placeholder",
        "leadingIcon",
        "trailingIcon",
        "prefix",
        "suffix",
        "supportingText",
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
        "Lkotlin/Function2;",
        "Landroidx/compose/ui/unit/e;",
        "Landroidx/compose/ui/text/m4;",
        "Lkotlin/ParameterName;",
        "name",
        "getResult",
        "onTextLayout",
        "Landroidx/compose/ui/graphics/j5;",
        "shape",
        "Landroidx/compose/material3/j40;",
        "colors",
        "Landroidx/compose/foundation/layout/g8;",
        "contentPadding",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "e",
        "(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Landroidx/compose/material3/v40;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;IIII)V",
        "c",
        "a",
        "Landroidx/compose/foundation/text/m5;",
        "SecureTextFieldKeyboardOptions",
        "b",
        "C",
        "DefaultObfuscationCharacter",
        "material3"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSecureTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SecureTextField.kt\nandroidx/compose/material3/SecureTextFieldKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,394:1\n75#2:395\n75#2:404\n1282#3,6:396\n1282#3,6:405\n646#4:402\n635#4:403\n646#4:411\n635#4:412\n*S KotlinDebug\n*F\n+ 1 SecureTextField.kt\nandroidx/compose/material3/SecureTextFieldKt\n*L\n131#1:395\n296#1:404\n158#1:396,6\n318#1:405,6\n161#1:402\n161#1:403\n321#1:411\n321#1:412\n*E\n"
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
    sput-object v0, Landroidx/compose/material3/dw;->a:Landroidx/compose/foundation/text/m5;

    .line 27
    return-void
.end method

.method public static synthetic a(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Landroidx/compose/material3/v40;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;IIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p28}, Landroidx/compose/material3/dw;->f(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Landroidx/compose/material3/v40;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;IIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Landroidx/compose/material3/v40;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;IIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p28}, Landroidx/compose/material3/dw;->d(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Landroidx/compose/material3/v40;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;IIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final c(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Landroidx/compose/material3/v40;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;IIII)V
    .locals 67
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
    .param p4    # Landroidx/compose/material3/v40;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function3;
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
    .param p8    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p11    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p13    # Landroidx/compose/foundation/text/input/c;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p16    # Landroidx/compose/foundation/text/m5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p17    # Landroidx/compose/foundation/text/input/f;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p18    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p19    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p20    # Landroidx/compose/material3/j40;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p21    # Landroidx/compose/foundation/layout/g8;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p22    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p23    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/q;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/ui/text/v4;",
            "Landroidx/compose/material3/v40;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/material3/w40;",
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
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/unit/e;",
            "-",
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/text/m4;",
            ">;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/graphics/j5;",
            "Landroidx/compose/material3/j40;",
            "Landroidx/compose/foundation/layout/g8;",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/runtime/h0;",
            "IIII)V"
        }
    .end annotation

    .prologue
    move/from16 v0, p24

    move/from16 v1, p25

    move/from16 v2, p26

    move/from16 v3, p27

    const v4, -0x104b4d10

    move-object/from16 v5, p23

    .line 1
    invoke-interface {v5, v4}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    move-result-object v5

    and-int/lit8 v6, v3, 0x1

    if-eqz v6, :cond_0

    or-int/lit8 v6, v0, 0x6

    move-object/from16 v15, p0

    goto :goto_1

    :cond_0
    and-int/lit8 v6, v0, 0x6

    move-object/from16 v15, p0

    if-nez v6, :cond_2

    invoke-interface {v5, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    const/4 v6, 0x4

    goto :goto_0

    :cond_1
    const/4 v6, 0x2

    :goto_0
    or-int/2addr v6, v0

    goto :goto_1

    :cond_2
    move v6, v0

    :goto_1
    and-int/lit8 v9, v3, 0x2

    if-eqz v9, :cond_4

    or-int/lit8 v6, v6, 0x30

    :cond_3
    move-object/from16 v12, p1

    goto :goto_3

    :cond_4
    and-int/lit8 v12, v0, 0x30

    if-nez v12, :cond_3

    move-object/from16 v12, p1

    invoke-interface {v5, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_5

    const/16 v13, 0x20

    goto :goto_2

    :cond_5
    const/16 v13, 0x10

    :goto_2
    or-int/2addr v6, v13

    :goto_3
    and-int/lit8 v13, v3, 0x4

    const/16 v16, 0x80

    if-eqz v13, :cond_7

    or-int/lit16 v6, v6, 0x180

    :cond_6
    move/from16 v7, p2

    goto :goto_5

    :cond_7
    and-int/lit16 v7, v0, 0x180

    if-nez v7, :cond_6

    move/from16 v7, p2

    invoke-interface {v5, v7}, Landroidx/compose/runtime/h0;->P(Z)Z

    move-result v17

    if-eqz v17, :cond_8

    const/16 v17, 0x100

    goto :goto_4

    :cond_8
    move/from16 v17, v16

    :goto_4
    or-int v6, v6, v17

    :goto_5
    and-int/lit16 v8, v0, 0xc00

    const/16 v18, 0x800

    const/16 v19, 0x400

    if-nez v8, :cond_b

    and-int/lit8 v8, v3, 0x8

    if-nez v8, :cond_9

    move-object/from16 v8, p3

    invoke-interface {v5, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_a

    move/from16 v20, v18

    goto :goto_6

    :cond_9
    move-object/from16 v8, p3

    :cond_a
    move/from16 v20, v19

    :goto_6
    or-int v6, v6, v20

    goto :goto_7

    :cond_b
    move-object/from16 v8, p3

    :goto_7
    and-int/lit16 v10, v0, 0x6000

    const/16 v21, 0x2000

    const/16 v22, 0x4000

    if-nez v10, :cond_e

    and-int/lit8 v10, v3, 0x10

    if-nez v10, :cond_c

    move-object/from16 v10, p4

    invoke-interface {v5, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v23

    if-eqz v23, :cond_d

    move/from16 v23, v22

    goto :goto_8

    :cond_c
    move-object/from16 v10, p4

    :cond_d
    move/from16 v23, v21

    :goto_8
    or-int v6, v6, v23

    goto :goto_9

    :cond_e
    move-object/from16 v10, p4

    :goto_9
    and-int/lit8 v23, v3, 0x20

    const/high16 v24, 0x10000

    const/high16 v25, 0x20000

    const/high16 v26, 0x30000

    if-eqz v23, :cond_f

    or-int v6, v6, v26

    move-object/from16 v11, p5

    goto :goto_b

    :cond_f
    and-int v27, v0, v26

    move-object/from16 v11, p5

    if-nez v27, :cond_11

    invoke-interface {v5, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v28

    if-eqz v28, :cond_10

    move/from16 v28, v25

    goto :goto_a

    :cond_10
    move/from16 v28, v24

    :goto_a
    or-int v6, v6, v28

    :cond_11
    :goto_b
    and-int/lit8 v28, v3, 0x40

    const/high16 v29, 0x100000

    const/high16 v30, 0x180000

    const/high16 v31, 0x80000

    if-eqz v28, :cond_12

    or-int v6, v6, v30

    move-object/from16 v14, p6

    goto :goto_d

    :cond_12
    and-int v32, v0, v30

    move-object/from16 v14, p6

    if-nez v32, :cond_14

    invoke-interface {v5, v14}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v33

    if-eqz v33, :cond_13

    move/from16 v33, v29

    goto :goto_c

    :cond_13
    move/from16 v33, v31

    :goto_c
    or-int v6, v6, v33

    :cond_14
    :goto_d
    and-int/lit16 v4, v3, 0x80

    const/high16 v34, 0x400000

    const/high16 v35, 0xc00000

    if-eqz v4, :cond_15

    or-int v6, v6, v35

    move-object/from16 v0, p7

    goto :goto_f

    :cond_15
    and-int v36, v0, v35

    move-object/from16 v0, p7

    if-nez v36, :cond_17

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v36

    if-eqz v36, :cond_16

    const/high16 v36, 0x800000

    goto :goto_e

    :cond_16
    move/from16 v36, v34

    :goto_e
    or-int v6, v6, v36

    :cond_17
    :goto_f
    and-int/lit16 v0, v3, 0x100

    const/high16 v36, 0x6000000

    if-eqz v0, :cond_19

    or-int v6, v6, v36

    :cond_18
    move/from16 v37, v0

    move-object/from16 v0, p8

    goto :goto_11

    :cond_19
    and-int v37, p24, v36

    if-nez v37, :cond_18

    move/from16 v37, v0

    move-object/from16 v0, p8

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v38

    if-eqz v38, :cond_1a

    const/high16 v38, 0x4000000

    goto :goto_10

    :cond_1a
    const/high16 v38, 0x2000000

    :goto_10
    or-int v6, v6, v38

    :goto_11
    and-int/lit16 v0, v3, 0x200

    const/high16 v38, 0x30000000

    if-eqz v0, :cond_1c

    or-int v6, v6, v38

    :cond_1b
    move/from16 v39, v0

    move-object/from16 v0, p9

    goto :goto_13

    :cond_1c
    and-int v39, p24, v38

    if-nez v39, :cond_1b

    move/from16 v39, v0

    move-object/from16 v0, p9

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v40

    if-eqz v40, :cond_1d

    const/high16 v40, 0x20000000

    goto :goto_12

    :cond_1d
    const/high16 v40, 0x10000000

    :goto_12
    or-int v6, v6, v40

    :goto_13
    and-int/lit16 v0, v3, 0x400

    if-eqz v0, :cond_1e

    or-int/lit8 v40, v1, 0x6

    move/from16 v41, v40

    move/from16 v40, v0

    move-object/from16 v0, p10

    goto :goto_15

    :cond_1e
    and-int/lit8 v40, v1, 0x6

    if-nez v40, :cond_20

    move/from16 v40, v0

    move-object/from16 v0, p10

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v41

    if-eqz v41, :cond_1f

    const/16 v41, 0x4

    goto :goto_14

    :cond_1f
    const/16 v41, 0x2

    :goto_14
    or-int v41, v1, v41

    goto :goto_15

    :cond_20
    move/from16 v40, v0

    move-object/from16 v0, p10

    move/from16 v41, v1

    :goto_15
    and-int/lit16 v0, v3, 0x800

    if-eqz v0, :cond_21

    or-int/lit8 v41, v41, 0x30

    move/from16 v42, v0

    :goto_16
    move/from16 v0, v41

    goto :goto_18

    :cond_21
    and-int/lit8 v42, v1, 0x30

    if-nez v42, :cond_23

    move/from16 v42, v0

    move-object/from16 v0, p11

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v43

    if-eqz v43, :cond_22

    const/16 v43, 0x20

    goto :goto_17

    :cond_22
    const/16 v43, 0x10

    :goto_17
    or-int v41, v41, v43

    goto :goto_16

    :cond_23
    move/from16 v42, v0

    move-object/from16 v0, p11

    goto :goto_16

    :goto_18
    move/from16 v41, v4

    and-int/lit16 v4, v3, 0x1000

    if-eqz v4, :cond_24

    or-int/lit16 v0, v0, 0x180

    goto :goto_1b

    :cond_24
    move/from16 v43, v0

    and-int/lit16 v0, v1, 0x180

    if-nez v0, :cond_26

    move/from16 v0, p12

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    move-result v44

    if-eqz v44, :cond_25

    const/16 v44, 0x100

    goto :goto_19

    :cond_25
    move/from16 v44, v16

    :goto_19
    or-int v43, v43, v44

    :goto_1a
    move/from16 v0, v43

    goto :goto_1b

    :cond_26
    move/from16 v0, p12

    goto :goto_1a

    :goto_1b
    move/from16 v43, v4

    and-int/lit16 v4, v3, 0x2000

    if-eqz v4, :cond_28

    or-int/lit16 v0, v0, 0xc00

    move/from16 v44, v0

    :cond_27
    move-object/from16 v0, p13

    goto :goto_1d

    :cond_28
    move/from16 v44, v0

    and-int/lit16 v0, v1, 0xc00

    if-nez v0, :cond_27

    move-object/from16 v0, p13

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v45

    if-eqz v45, :cond_29

    goto :goto_1c

    :cond_29
    move/from16 v18, v19

    :goto_1c
    or-int v18, v44, v18

    move/from16 v44, v18

    :goto_1d
    and-int/lit16 v0, v1, 0x6000

    if-nez v0, :cond_2c

    and-int/lit16 v0, v3, 0x4000

    if-nez v0, :cond_2a

    move/from16 v0, p14

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->T(I)Z

    move-result v18

    if-eqz v18, :cond_2b

    move/from16 v21, v22

    goto :goto_1e

    :cond_2a
    move/from16 v0, p14

    :cond_2b
    :goto_1e
    or-int v44, v44, v21

    goto :goto_1f

    :cond_2c
    move/from16 v0, p14

    :goto_1f
    const v18, 0x8000

    and-int v18, v3, v18

    if-eqz v18, :cond_2d

    or-int v44, v44, v26

    move/from16 v0, p15

    goto :goto_21

    :cond_2d
    and-int v19, v1, v26

    move/from16 v0, p15

    if-nez v19, :cond_2f

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->W(C)Z

    move-result v19

    if-eqz v19, :cond_2e

    move/from16 v19, v25

    goto :goto_20

    :cond_2e
    move/from16 v19, v24

    :goto_20
    or-int v44, v44, v19

    :cond_2f
    :goto_21
    and-int v19, v3, v24

    if-eqz v19, :cond_30

    or-int v44, v44, v30

    move-object/from16 v0, p16

    goto :goto_23

    :cond_30
    and-int v21, v1, v30

    move-object/from16 v0, p16

    if-nez v21, :cond_32

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v21

    if-eqz v21, :cond_31

    move/from16 v21, v29

    goto :goto_22

    :cond_31
    move/from16 v21, v31

    :goto_22
    or-int v44, v44, v21

    :cond_32
    :goto_23
    and-int v21, v3, v25

    if-eqz v21, :cond_33

    or-int v44, v44, v35

    move-object/from16 v0, p17

    goto :goto_25

    :cond_33
    and-int v22, v1, v35

    move-object/from16 v0, p17

    if-nez v22, :cond_35

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v22

    if-eqz v22, :cond_34

    const/high16 v22, 0x800000

    goto :goto_24

    :cond_34
    move/from16 v22, v34

    :goto_24
    or-int v44, v44, v22

    :cond_35
    :goto_25
    const/high16 v22, 0x40000

    and-int v22, v3, v22

    if-eqz v22, :cond_36

    or-int v44, v44, v36

    move-object/from16 v0, p18

    goto :goto_27

    :cond_36
    and-int v24, v1, v36

    move-object/from16 v0, p18

    if-nez v24, :cond_38

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v24

    if-eqz v24, :cond_37

    const/high16 v24, 0x4000000

    goto :goto_26

    :cond_37
    const/high16 v24, 0x2000000

    :goto_26
    or-int v44, v44, v24

    :cond_38
    :goto_27
    and-int v24, v1, v38

    if-nez v24, :cond_3a

    and-int v24, v3, v31

    move-object/from16 v0, p19

    if-nez v24, :cond_39

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v24

    if-eqz v24, :cond_39

    const/high16 v24, 0x20000000

    goto :goto_28

    :cond_39
    const/high16 v24, 0x10000000

    :goto_28
    or-int v44, v44, v24

    goto :goto_29

    :cond_3a
    move-object/from16 v0, p19

    :goto_29
    and-int/lit8 v24, v2, 0x6

    if-nez v24, :cond_3c

    and-int v24, v3, v29

    move-object/from16 v0, p20

    if-nez v24, :cond_3b

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v24

    if-eqz v24, :cond_3b

    const/16 v17, 0x4

    goto :goto_2a

    :cond_3b
    const/16 v17, 0x2

    :goto_2a
    or-int v17, v2, v17

    goto :goto_2b

    :cond_3c
    move-object/from16 v0, p20

    move/from16 v17, v2

    :goto_2b
    and-int/lit8 v24, v2, 0x30

    if-nez v24, :cond_3e

    const/high16 v24, 0x200000

    and-int v24, v3, v24

    move-object/from16 v0, p21

    if-nez v24, :cond_3d

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v24

    if-eqz v24, :cond_3d

    const/16 v20, 0x20

    goto :goto_2c

    :cond_3d
    const/16 v20, 0x10

    :goto_2c
    or-int v17, v17, v20

    :goto_2d
    move/from16 v0, v17

    goto :goto_2e

    :cond_3e
    move-object/from16 v0, p21

    goto :goto_2d

    :goto_2e
    and-int v17, v3, v34

    if-eqz v17, :cond_3f

    or-int/lit16 v0, v0, 0x180

    goto :goto_30

    :cond_3f
    move/from16 v20, v0

    and-int/lit16 v0, v2, 0x180

    if-nez v0, :cond_41

    move-object/from16 v0, p22

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v24

    if-eqz v24, :cond_40

    const/16 v32, 0x100

    goto :goto_2f

    :cond_40
    move/from16 v32, v16

    :goto_2f
    or-int v16, v20, v32

    move/from16 v0, v16

    goto :goto_30

    :cond_41
    move-object/from16 v0, p22

    move/from16 v0, v20

    :goto_30
    const v16, 0x12492493

    and-int v1, v6, v16

    const v2, 0x12492492

    move/from16 v16, v4

    if-ne v1, v2, :cond_43

    const v1, 0x12492493

    and-int v1, v44, v1

    const v2, 0x12492492

    if-ne v1, v2, :cond_43

    and-int/lit16 v0, v0, 0x93

    const/16 v1, 0x92

    if-eq v0, v1, :cond_42

    goto :goto_31

    :cond_42
    const/4 v0, 0x0

    goto :goto_32

    :cond_43
    :goto_31
    const/4 v0, 0x1

    :goto_32
    and-int/lit8 v1, v6, 0x1

    invoke-interface {v5, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    move-result v0

    if-eqz v0, :cond_65

    invoke-interface {v5}, Landroidx/compose/runtime/h0;->u0()V

    and-int/lit8 v0, p24, 0x1

    const v1, -0xe001

    if-eqz v0, :cond_49

    invoke-interface {v5}, Landroidx/compose/runtime/h0;->H()Z

    move-result v0

    if-eqz v0, :cond_44

    goto :goto_33

    .line 2
    :cond_44
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->E()V

    and-int/lit8 v0, v3, 0x8

    if-eqz v0, :cond_45

    and-int/lit16 v6, v6, -0x1c01

    :cond_45
    and-int/lit8 v0, v3, 0x10

    if-eqz v0, :cond_46

    and-int/2addr v6, v1

    :cond_46
    and-int/lit16 v0, v3, 0x4000

    if-eqz v0, :cond_47

    and-int v44, v44, v1

    :cond_47
    and-int v0, v3, v31

    if-eqz v0, :cond_48

    const v0, -0x70000001

    and-int v44, v44, v0

    :cond_48
    move-object v0, v12

    move-object v12, v10

    move-object v10, v0

    move-object/from16 v19, p7

    move-object/from16 v20, p8

    move-object/from16 v21, p9

    move-object/from16 v22, p10

    move-object/from16 v23, p11

    move/from16 v13, p12

    move-object/from16 v25, p13

    move/from16 v30, p14

    move/from16 v31, p15

    move-object/from16 v27, p16

    move-object/from16 v28, p17

    move-object/from16 v29, p18

    move-object/from16 v32, p19

    move-object/from16 v24, p21

    move-object/from16 v0, p22

    move-object/from16 v18, v14

    move/from16 v1, v44

    move-object/from16 v14, p20

    goto/16 :goto_43

    :cond_49
    :goto_33
    if-eqz v9, :cond_4a

    .line 3
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    move-object v12, v0

    :cond_4a
    if-eqz v13, :cond_4b

    const/4 v7, 0x1

    :cond_4b
    and-int/lit8 v0, v3, 0x8

    if-eqz v0, :cond_4c

    .line 4
    invoke-static {}, Landroidx/compose/material3/q50;->I()Landroidx/compose/runtime/g6;

    move-result-object v0

    .line 5
    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/compose/ui/text/v4;

    and-int/lit16 v6, v6, -0x1c01

    move-object v8, v0

    :cond_4c
    and-int/lit8 v0, v3, 0x10

    if-eqz v0, :cond_4d

    .line 6
    new-instance v45, Landroidx/compose/material3/v40$b;

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v46, 0x0

    const/16 v49, 0x7

    const/16 v50, 0x0

    invoke-direct/range {v45 .. v50}, Landroidx/compose/material3/v40$b;-><init>(ZLandroidx/compose/ui/e$b;Landroidx/compose/ui/e$b;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    and-int v0, v6, v1

    move v6, v0

    move-object/from16 v10, v45

    :cond_4d
    if-eqz v23, :cond_4e

    const/4 v11, 0x0

    :cond_4e
    if-eqz v28, :cond_4f

    const/4 v14, 0x0

    :cond_4f
    if-eqz v41, :cond_50

    const/4 v2, 0x0

    goto :goto_34

    :cond_50
    move-object/from16 v2, p7

    :goto_34
    if-eqz v37, :cond_51

    const/4 v9, 0x0

    goto :goto_35

    :cond_51
    move-object/from16 v9, p8

    :goto_35
    if-eqz v39, :cond_52

    const/4 v13, 0x0

    goto :goto_36

    :cond_52
    move-object/from16 v13, p9

    :goto_36
    if-eqz v40, :cond_53

    const/16 v20, 0x0

    goto :goto_37

    :cond_53
    move-object/from16 v20, p10

    :goto_37
    if-eqz v42, :cond_54

    const/16 v23, 0x0

    goto :goto_38

    :cond_54
    move-object/from16 v23, p11

    :goto_38
    if-eqz v43, :cond_55

    const/16 v24, 0x0

    goto :goto_39

    :cond_55
    move/from16 v24, p12

    :goto_39
    if-eqz v16, :cond_56

    const/16 v16, 0x0

    goto :goto_3a

    :cond_56
    move-object/from16 v16, p13

    :goto_3a
    and-int/lit16 v0, v3, 0x4000

    if-eqz v0, :cond_57

    .line 7
    sget-object v0, Landroidx/compose/foundation/text/input/u;->b:Landroidx/compose/foundation/text/input/u$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Landroidx/compose/foundation/text/input/u;->b()I

    move-result v0

    and-int v44, v44, v1

    goto :goto_3b

    :cond_57
    move/from16 v0, p14

    :goto_3b
    if-eqz v18, :cond_58

    const/16 v1, 0x2022

    goto :goto_3c

    :cond_58
    move/from16 v1, p15

    :goto_3c
    if-eqz v19, :cond_59

    .line 9
    sget-object v18, Landroidx/compose/material3/dw;->a:Landroidx/compose/foundation/text/m5;

    goto :goto_3d

    :cond_59
    move-object/from16 v18, p16

    :goto_3d
    if-eqz v21, :cond_5a

    const/16 v19, 0x0

    goto :goto_3e

    :cond_5a
    move-object/from16 v19, p17

    :goto_3e
    if-eqz v22, :cond_5b

    const/16 v21, 0x0

    goto :goto_3f

    :cond_5b
    move-object/from16 v21, p18

    :goto_3f
    and-int v22, v3, v31

    const/4 v4, 0x6

    move/from16 p2, v0

    if-eqz v22, :cond_5c

    .line 10
    sget-object v0, Landroidx/compose/material3/nq;->a:Landroidx/compose/material3/nq;

    invoke-virtual {v0, v5, v4}, Landroidx/compose/material3/nq;->s(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    move-result-object v0

    const v22, -0x70000001

    and-int v22, v44, v22

    move/from16 v44, v22

    goto :goto_40

    :cond_5c
    move-object/from16 v0, p19

    :goto_40
    and-int v22, v3, v29

    move-object/from16 p3, v0

    if-eqz v22, :cond_5d

    .line 11
    sget-object v0, Landroidx/compose/material3/nq;->a:Landroidx/compose/material3/nq;

    invoke-virtual {v0, v5, v4}, Landroidx/compose/material3/nq;->j(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/j40;

    move-result-object v0

    goto :goto_41

    :cond_5d
    move-object/from16 v0, p20

    :goto_41
    const/high16 v4, 0x200000

    and-int/2addr v4, v3

    if-eqz v4, :cond_5e

    .line 12
    sget-object v4, Landroidx/compose/material3/nq;->a:Landroidx/compose/material3/nq;

    const/16 v22, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0xf

    const/16 v29, 0x0

    move-object/from16 p4, v4

    move/from16 p7, v22

    move/from16 p8, v25

    move/from16 p5, v26

    move/from16 p6, v27

    move/from16 p9, v28

    move-object/from16 p10, v29

    invoke-static/range {p4 .. p10}, Landroidx/compose/material3/nq;->m(Landroidx/compose/material3/nq;FFFFILjava/lang/Object;)Landroidx/compose/foundation/layout/g8;

    move-result-object v4

    goto :goto_42

    :cond_5e
    move-object/from16 v4, p21

    :goto_42
    move-object/from16 v22, v12

    move-object v12, v10

    move-object/from16 v10, v22

    move/from16 v30, p2

    move-object/from16 v32, p3

    move/from16 v31, v1

    move-object/from16 v25, v16

    move-object/from16 v27, v18

    move-object/from16 v28, v19

    move-object/from16 v22, v20

    move-object/from16 v29, v21

    move/from16 v1, v44

    move-object/from16 v19, v2

    move-object/from16 v20, v9

    move-object/from16 v21, v13

    move-object/from16 v18, v14

    move/from16 v13, v24

    move-object v14, v0

    move-object/from16 v24, v4

    if-eqz v17, :cond_5f

    const/4 v0, 0x0

    goto :goto_43

    :cond_5f
    move-object/from16 v0, p22

    .line 13
    :goto_43
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->i0()V

    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v2

    if-eqz v2, :cond_60

    const-string v2, "androidx.compose.material3.OutlinedSecureTextField (SecureTextField.kt:315)"

    const v4, -0x104b4d10

    invoke-static {v4, v6, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    :cond_60
    if-nez v0, :cond_62

    const v1, -0x2ac6ed15

    .line 14
    invoke-interface {v5, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 15
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v1

    .line 16
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v2

    if-ne v1, v2, :cond_61

    .line 17
    invoke-static {}, Landroidx/compose/foundation/interaction/i;->a()Landroidx/compose/foundation/interaction/j;

    move-result-object v1

    .line 18
    invoke-interface {v5, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 19
    :cond_61
    check-cast v1, Landroidx/compose/foundation/interaction/j;

    invoke-interface {v5}, Landroidx/compose/runtime/h0;->J()V

    goto :goto_44

    :cond_62
    const v1, -0x2aab9694

    invoke-interface {v5, v1}, Landroidx/compose/runtime/h0;->N(I)V

    invoke-interface {v5}, Landroidx/compose/runtime/h0;->J()V

    move-object v1, v0

    :goto_44
    const v2, -0x2aab7eb6

    .line 20
    invoke-interface {v5, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 21
    invoke-virtual {v8}, Landroidx/compose/ui/text/v4;->t()J

    move-result-wide v16

    const-wide/16 v35, 0x10

    cmp-long v2, v16, v35

    if-eqz v2, :cond_63

    :goto_45
    move-wide/from16 v36, v16

    goto :goto_46

    :cond_63
    const/4 v2, 0x0

    .line 22
    invoke-static {v1, v5, v2}, Landroidx/compose/foundation/interaction/d;->a(Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    move-result-object v2

    invoke-interface {v2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    .line 23
    invoke-virtual {v14, v7, v13, v2}, Landroidx/compose/material3/j40;->f0(ZZZ)J

    move-result-wide v16

    goto :goto_45

    .line 24
    :goto_46
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->J()V

    .line 25
    new-instance v35, Landroidx/compose/ui/text/v4;

    const/16 v63, 0x0

    const/16 v64, 0x0

    const-wide/16 v38, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const-wide/16 v45, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const-wide/16 v50, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const/16 v55, 0x0

    const/16 v56, 0x0

    const-wide/16 v57, 0x0

    const/16 v59, 0x0

    const/16 v60, 0x0

    const/16 v61, 0x0

    const/16 v62, 0x0

    const v65, 0xfffffe

    const/16 v66, 0x0

    invoke-direct/range {v35 .. v66}, Landroidx/compose/ui/text/v4;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object/from16 v2, v35

    invoke-virtual {v8, v2}, Landroidx/compose/ui/text/v4;->e0(Landroidx/compose/ui/text/v4;)Landroidx/compose/ui/text/v4;

    move-result-object v26

    .line 26
    invoke-static {}, Landroidx/compose/foundation/text/selection/x5;->c()Landroidx/compose/runtime/g6;

    move-result-object v2

    invoke-virtual {v14}, Landroidx/compose/material3/j40;->M()Landroidx/compose/foundation/text/selection/v5;

    move-result-object v4

    .line 27
    invoke-virtual {v2, v4}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    move-result-object v2

    .line 28
    new-instance v9, Landroidx/compose/material3/dw$a;

    move-object/from16 v17, v1

    move/from16 v16, v7

    invoke-direct/range {v9 .. v32}, Landroidx/compose/material3/dw$a;-><init>(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/v40;ZLandroidx/compose/material3/j40;Landroidx/compose/foundation/text/input/q;ZLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/text/input/c;Landroidx/compose/ui/text/v4;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Lkotlin/jvm/functions/Function2;ICLandroidx/compose/ui/graphics/j5;)V

    const/16 v1, 0x36

    const v4, 0x44657630

    const/4 v6, 0x1

    invoke-static {v4, v6, v9, v5, v1}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    move-result-object v1

    sget v4, Landroidx/compose/runtime/h6;->i:I

    or-int/lit8 v4, v4, 0x30

    invoke-static {v2, v1, v5, v4}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v1

    if-eqz v1, :cond_64

    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    :cond_64
    move-object/from16 v2, v23

    move-object/from16 v23, v0

    move-object v0, v5

    move-object v5, v12

    move-object v12, v2

    move-object v4, v8

    move-object v2, v10

    move-object v6, v11

    move/from16 v3, v16

    move-object/from16 v7, v18

    move-object/from16 v8, v19

    move-object/from16 v9, v20

    move-object/from16 v10, v21

    move-object/from16 v11, v22

    move-object/from16 v22, v24

    move-object/from16 v17, v27

    move-object/from16 v18, v28

    move-object/from16 v19, v29

    move/from16 v15, v30

    move/from16 v16, v31

    move-object/from16 v20, v32

    move-object/from16 v21, v14

    move-object/from16 v14, v25

    goto :goto_47

    .line 29
    :cond_65
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->E()V

    move-object/from16 v9, p8

    move/from16 v13, p12

    move/from16 v15, p14

    move/from16 v16, p15

    move-object/from16 v17, p16

    move-object/from16 v18, p17

    move-object/from16 v19, p18

    move-object/from16 v20, p19

    move-object/from16 v21, p20

    move-object/from16 v22, p21

    move-object/from16 v23, p22

    move-object v0, v5

    move v3, v7

    move-object v4, v8

    move-object v5, v10

    move-object v6, v11

    move-object v2, v12

    move-object v7, v14

    move-object/from16 v8, p7

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move-object/from16 v14, p13

    .line 30
    :goto_47
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    move-result-object v28

    if-eqz v28, :cond_66

    new-instance v0, Landroidx/compose/material3/aw;

    move-object/from16 v1, p0

    move/from16 v24, p24

    move/from16 v25, p25

    move/from16 v26, p26

    move/from16 v27, p27

    invoke-direct/range {v0 .. v27}, Landroidx/compose/material3/aw;-><init>(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Landroidx/compose/material3/v40;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;IIII)V

    move-object/from16 v1, v28

    check-cast v1, Landroidx/compose/runtime/m6;

    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    :cond_66
    return-void
.end method

.method private static final d(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Landroidx/compose/material3/v40;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;IIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 29

    .prologue
    .line 1
    or-int/lit8 v0, p23, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v25

    .line 7
    invoke-static/range {p24 .. p24}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v26

    .line 11
    invoke-static/range {p25 .. p25}, Landroidx/compose/runtime/n6;->a(I)I

    .line 14
    move-result v27

    .line 15
    move-object/from16 v1, p0

    .line 17
    move-object/from16 v2, p1

    .line 19
    move/from16 v3, p2

    .line 21
    move-object/from16 v4, p3

    .line 23
    move-object/from16 v5, p4

    .line 25
    move-object/from16 v6, p5

    .line 27
    move-object/from16 v7, p6

    .line 29
    move-object/from16 v8, p7

    .line 31
    move-object/from16 v9, p8

    .line 33
    move-object/from16 v10, p9

    .line 35
    move-object/from16 v11, p10

    .line 37
    move-object/from16 v12, p11

    .line 39
    move/from16 v13, p12

    .line 41
    move-object/from16 v14, p13

    .line 43
    move/from16 v15, p14

    .line 45
    move/from16 v16, p15

    .line 47
    move-object/from16 v17, p16

    .line 49
    move-object/from16 v18, p17

    .line 51
    move-object/from16 v19, p18

    .line 53
    move-object/from16 v20, p19

    .line 55
    move-object/from16 v21, p20

    .line 57
    move-object/from16 v22, p21

    .line 59
    move-object/from16 v23, p22

    .line 61
    move/from16 v28, p26

    .line 63
    move-object/from16 v24, p27

    .line 65
    invoke-static/range {v1 .. v28}, Landroidx/compose/material3/dw;->c(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Landroidx/compose/material3/v40;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;IIII)V

    .line 68
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    return-object v0
.end method

.method public static final e(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Landroidx/compose/material3/v40;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;IIII)V
    .locals 67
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
    .param p4    # Landroidx/compose/material3/v40;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function3;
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
    .param p8    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p11    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p13    # Landroidx/compose/foundation/text/input/c;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p16    # Landroidx/compose/foundation/text/m5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p17    # Landroidx/compose/foundation/text/input/f;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p18    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p19    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p20    # Landroidx/compose/material3/j40;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p21    # Landroidx/compose/foundation/layout/g8;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p22    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p23    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/q;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/ui/text/v4;",
            "Landroidx/compose/material3/v40;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/material3/w40;",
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
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/unit/e;",
            "-",
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/text/m4;",
            ">;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/graphics/j5;",
            "Landroidx/compose/material3/j40;",
            "Landroidx/compose/foundation/layout/g8;",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/runtime/h0;",
            "IIII)V"
        }
    .end annotation

    .prologue
    move/from16 v0, p24

    move/from16 v1, p25

    move/from16 v2, p26

    move/from16 v3, p27

    const v4, 0x4629a2ee

    move-object/from16 v5, p23

    .line 1
    invoke-interface {v5, v4}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    move-result-object v5

    and-int/lit8 v6, v3, 0x1

    if-eqz v6, :cond_0

    or-int/lit8 v6, v0, 0x6

    move-object/from16 v13, p0

    goto :goto_1

    :cond_0
    and-int/lit8 v6, v0, 0x6

    move-object/from16 v13, p0

    if-nez v6, :cond_2

    invoke-interface {v5, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    const/4 v6, 0x4

    goto :goto_0

    :cond_1
    const/4 v6, 0x2

    :goto_0
    or-int/2addr v6, v0

    goto :goto_1

    :cond_2
    move v6, v0

    :goto_1
    and-int/lit8 v9, v3, 0x2

    if-eqz v9, :cond_4

    or-int/lit8 v6, v6, 0x30

    :cond_3
    move-object/from16 v12, p1

    goto :goto_3

    :cond_4
    and-int/lit8 v12, v0, 0x30

    if-nez v12, :cond_3

    move-object/from16 v12, p1

    invoke-interface {v5, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_5

    const/16 v14, 0x20

    goto :goto_2

    :cond_5
    const/16 v14, 0x10

    :goto_2
    or-int/2addr v6, v14

    :goto_3
    and-int/lit8 v14, v3, 0x4

    const/16 v16, 0x80

    if-eqz v14, :cond_7

    or-int/lit16 v6, v6, 0x180

    :cond_6
    move/from16 v7, p2

    goto :goto_5

    :cond_7
    and-int/lit16 v7, v0, 0x180

    if-nez v7, :cond_6

    move/from16 v7, p2

    invoke-interface {v5, v7}, Landroidx/compose/runtime/h0;->P(Z)Z

    move-result v17

    if-eqz v17, :cond_8

    const/16 v17, 0x100

    goto :goto_4

    :cond_8
    move/from16 v17, v16

    :goto_4
    or-int v6, v6, v17

    :goto_5
    and-int/lit16 v8, v0, 0xc00

    const/16 v18, 0x800

    const/16 v19, 0x400

    if-nez v8, :cond_b

    and-int/lit8 v8, v3, 0x8

    if-nez v8, :cond_9

    move-object/from16 v8, p3

    invoke-interface {v5, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_a

    move/from16 v20, v18

    goto :goto_6

    :cond_9
    move-object/from16 v8, p3

    :cond_a
    move/from16 v20, v19

    :goto_6
    or-int v6, v6, v20

    goto :goto_7

    :cond_b
    move-object/from16 v8, p3

    :goto_7
    and-int/lit16 v10, v0, 0x6000

    const/16 v21, 0x2000

    const/16 v22, 0x4000

    if-nez v10, :cond_e

    and-int/lit8 v10, v3, 0x10

    if-nez v10, :cond_c

    move-object/from16 v10, p4

    invoke-interface {v5, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v23

    if-eqz v23, :cond_d

    move/from16 v23, v22

    goto :goto_8

    :cond_c
    move-object/from16 v10, p4

    :cond_d
    move/from16 v23, v21

    :goto_8
    or-int v6, v6, v23

    goto :goto_9

    :cond_e
    move-object/from16 v10, p4

    :goto_9
    and-int/lit8 v23, v3, 0x20

    const/high16 v24, 0x10000

    const/high16 v25, 0x20000

    const/high16 v26, 0x30000

    if-eqz v23, :cond_f

    or-int v6, v6, v26

    move-object/from16 v11, p5

    goto :goto_b

    :cond_f
    and-int v27, v0, v26

    move-object/from16 v11, p5

    if-nez v27, :cond_11

    invoke-interface {v5, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v28

    if-eqz v28, :cond_10

    move/from16 v28, v25

    goto :goto_a

    :cond_10
    move/from16 v28, v24

    :goto_a
    or-int v6, v6, v28

    :cond_11
    :goto_b
    and-int/lit8 v28, v3, 0x40

    const/high16 v29, 0x100000

    const/high16 v30, 0x180000

    const/high16 v31, 0x80000

    if-eqz v28, :cond_12

    or-int v6, v6, v30

    move-object/from16 v15, p6

    goto :goto_d

    :cond_12
    and-int v32, v0, v30

    move-object/from16 v15, p6

    if-nez v32, :cond_14

    invoke-interface {v5, v15}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v33

    if-eqz v33, :cond_13

    move/from16 v33, v29

    goto :goto_c

    :cond_13
    move/from16 v33, v31

    :goto_c
    or-int v6, v6, v33

    :cond_14
    :goto_d
    and-int/lit16 v4, v3, 0x80

    const/high16 v34, 0x400000

    const/high16 v35, 0xc00000

    if-eqz v4, :cond_15

    or-int v6, v6, v35

    move-object/from16 v0, p7

    goto :goto_f

    :cond_15
    and-int v36, v0, v35

    move-object/from16 v0, p7

    if-nez v36, :cond_17

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v36

    if-eqz v36, :cond_16

    const/high16 v36, 0x800000

    goto :goto_e

    :cond_16
    move/from16 v36, v34

    :goto_e
    or-int v6, v6, v36

    :cond_17
    :goto_f
    and-int/lit16 v0, v3, 0x100

    const/high16 v36, 0x6000000

    if-eqz v0, :cond_19

    or-int v6, v6, v36

    :cond_18
    move/from16 v37, v0

    move-object/from16 v0, p8

    goto :goto_11

    :cond_19
    and-int v37, p24, v36

    if-nez v37, :cond_18

    move/from16 v37, v0

    move-object/from16 v0, p8

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v38

    if-eqz v38, :cond_1a

    const/high16 v38, 0x4000000

    goto :goto_10

    :cond_1a
    const/high16 v38, 0x2000000

    :goto_10
    or-int v6, v6, v38

    :goto_11
    and-int/lit16 v0, v3, 0x200

    const/high16 v38, 0x30000000

    if-eqz v0, :cond_1c

    or-int v6, v6, v38

    :cond_1b
    move/from16 v39, v0

    move-object/from16 v0, p9

    goto :goto_13

    :cond_1c
    and-int v39, p24, v38

    if-nez v39, :cond_1b

    move/from16 v39, v0

    move-object/from16 v0, p9

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v40

    if-eqz v40, :cond_1d

    const/high16 v40, 0x20000000

    goto :goto_12

    :cond_1d
    const/high16 v40, 0x10000000

    :goto_12
    or-int v6, v6, v40

    :goto_13
    and-int/lit16 v0, v3, 0x400

    if-eqz v0, :cond_1e

    or-int/lit8 v40, v1, 0x6

    move/from16 v41, v40

    move/from16 v40, v0

    move-object/from16 v0, p10

    goto :goto_15

    :cond_1e
    and-int/lit8 v40, v1, 0x6

    if-nez v40, :cond_20

    move/from16 v40, v0

    move-object/from16 v0, p10

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v41

    if-eqz v41, :cond_1f

    const/16 v41, 0x4

    goto :goto_14

    :cond_1f
    const/16 v41, 0x2

    :goto_14
    or-int v41, v1, v41

    goto :goto_15

    :cond_20
    move/from16 v40, v0

    move-object/from16 v0, p10

    move/from16 v41, v1

    :goto_15
    and-int/lit16 v0, v3, 0x800

    if-eqz v0, :cond_21

    or-int/lit8 v41, v41, 0x30

    move/from16 v42, v0

    :goto_16
    move/from16 v0, v41

    goto :goto_18

    :cond_21
    and-int/lit8 v42, v1, 0x30

    if-nez v42, :cond_23

    move/from16 v42, v0

    move-object/from16 v0, p11

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v43

    if-eqz v43, :cond_22

    const/16 v43, 0x20

    goto :goto_17

    :cond_22
    const/16 v43, 0x10

    :goto_17
    or-int v41, v41, v43

    goto :goto_16

    :cond_23
    move/from16 v42, v0

    move-object/from16 v0, p11

    goto :goto_16

    :goto_18
    move/from16 v41, v4

    and-int/lit16 v4, v3, 0x1000

    if-eqz v4, :cond_24

    or-int/lit16 v0, v0, 0x180

    goto :goto_1b

    :cond_24
    move/from16 v43, v0

    and-int/lit16 v0, v1, 0x180

    if-nez v0, :cond_26

    move/from16 v0, p12

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    move-result v44

    if-eqz v44, :cond_25

    const/16 v44, 0x100

    goto :goto_19

    :cond_25
    move/from16 v44, v16

    :goto_19
    or-int v43, v43, v44

    :goto_1a
    move/from16 v0, v43

    goto :goto_1b

    :cond_26
    move/from16 v0, p12

    goto :goto_1a

    :goto_1b
    move/from16 v43, v4

    and-int/lit16 v4, v3, 0x2000

    if-eqz v4, :cond_28

    or-int/lit16 v0, v0, 0xc00

    move/from16 v44, v0

    :cond_27
    move-object/from16 v0, p13

    goto :goto_1d

    :cond_28
    move/from16 v44, v0

    and-int/lit16 v0, v1, 0xc00

    if-nez v0, :cond_27

    move-object/from16 v0, p13

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v45

    if-eqz v45, :cond_29

    goto :goto_1c

    :cond_29
    move/from16 v18, v19

    :goto_1c
    or-int v18, v44, v18

    move/from16 v44, v18

    :goto_1d
    and-int/lit16 v0, v1, 0x6000

    if-nez v0, :cond_2c

    and-int/lit16 v0, v3, 0x4000

    if-nez v0, :cond_2a

    move/from16 v0, p14

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->T(I)Z

    move-result v18

    if-eqz v18, :cond_2b

    move/from16 v21, v22

    goto :goto_1e

    :cond_2a
    move/from16 v0, p14

    :cond_2b
    :goto_1e
    or-int v44, v44, v21

    goto :goto_1f

    :cond_2c
    move/from16 v0, p14

    :goto_1f
    const v18, 0x8000

    and-int v18, v3, v18

    if-eqz v18, :cond_2d

    or-int v44, v44, v26

    move/from16 v0, p15

    goto :goto_21

    :cond_2d
    and-int v19, v1, v26

    move/from16 v0, p15

    if-nez v19, :cond_2f

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->W(C)Z

    move-result v19

    if-eqz v19, :cond_2e

    move/from16 v19, v25

    goto :goto_20

    :cond_2e
    move/from16 v19, v24

    :goto_20
    or-int v44, v44, v19

    :cond_2f
    :goto_21
    and-int v19, v3, v24

    if-eqz v19, :cond_30

    or-int v44, v44, v30

    move-object/from16 v0, p16

    goto :goto_23

    :cond_30
    and-int v21, v1, v30

    move-object/from16 v0, p16

    if-nez v21, :cond_32

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v21

    if-eqz v21, :cond_31

    move/from16 v21, v29

    goto :goto_22

    :cond_31
    move/from16 v21, v31

    :goto_22
    or-int v44, v44, v21

    :cond_32
    :goto_23
    and-int v21, v3, v25

    if-eqz v21, :cond_33

    or-int v44, v44, v35

    move-object/from16 v0, p17

    goto :goto_25

    :cond_33
    and-int v22, v1, v35

    move-object/from16 v0, p17

    if-nez v22, :cond_35

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v22

    if-eqz v22, :cond_34

    const/high16 v22, 0x800000

    goto :goto_24

    :cond_34
    move/from16 v22, v34

    :goto_24
    or-int v44, v44, v22

    :cond_35
    :goto_25
    const/high16 v22, 0x40000

    and-int v22, v3, v22

    if-eqz v22, :cond_36

    or-int v44, v44, v36

    move-object/from16 v0, p18

    goto :goto_27

    :cond_36
    and-int v24, v1, v36

    move-object/from16 v0, p18

    if-nez v24, :cond_38

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v24

    if-eqz v24, :cond_37

    const/high16 v24, 0x4000000

    goto :goto_26

    :cond_37
    const/high16 v24, 0x2000000

    :goto_26
    or-int v44, v44, v24

    :cond_38
    :goto_27
    and-int v24, v1, v38

    if-nez v24, :cond_3a

    and-int v24, v3, v31

    move-object/from16 v0, p19

    if-nez v24, :cond_39

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v24

    if-eqz v24, :cond_39

    const/high16 v24, 0x20000000

    goto :goto_28

    :cond_39
    const/high16 v24, 0x10000000

    :goto_28
    or-int v44, v44, v24

    goto :goto_29

    :cond_3a
    move-object/from16 v0, p19

    :goto_29
    and-int/lit8 v24, v2, 0x6

    if-nez v24, :cond_3c

    and-int v24, v3, v29

    move-object/from16 v0, p20

    if-nez v24, :cond_3b

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v24

    if-eqz v24, :cond_3b

    const/16 v17, 0x4

    goto :goto_2a

    :cond_3b
    const/16 v17, 0x2

    :goto_2a
    or-int v17, v2, v17

    goto :goto_2b

    :cond_3c
    move-object/from16 v0, p20

    move/from16 v17, v2

    :goto_2b
    and-int/lit8 v24, v2, 0x30

    if-nez v24, :cond_3e

    const/high16 v24, 0x200000

    and-int v24, v3, v24

    move-object/from16 v0, p21

    if-nez v24, :cond_3d

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v24

    if-eqz v24, :cond_3d

    const/16 v20, 0x20

    goto :goto_2c

    :cond_3d
    const/16 v20, 0x10

    :goto_2c
    or-int v17, v17, v20

    :goto_2d
    move/from16 v0, v17

    goto :goto_2e

    :cond_3e
    move-object/from16 v0, p21

    goto :goto_2d

    :goto_2e
    and-int v17, v3, v34

    if-eqz v17, :cond_3f

    or-int/lit16 v0, v0, 0x180

    goto :goto_30

    :cond_3f
    move/from16 v20, v0

    and-int/lit16 v0, v2, 0x180

    if-nez v0, :cond_41

    move-object/from16 v0, p22

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v24

    if-eqz v24, :cond_40

    const/16 v32, 0x100

    goto :goto_2f

    :cond_40
    move/from16 v32, v16

    :goto_2f
    or-int v16, v20, v32

    move/from16 v0, v16

    goto :goto_30

    :cond_41
    move-object/from16 v0, p22

    move/from16 v0, v20

    :goto_30
    const v16, 0x12492493

    and-int v1, v6, v16

    const v2, 0x12492492

    move/from16 v16, v4

    if-ne v1, v2, :cond_43

    const v1, 0x12492493

    and-int v1, v44, v1

    const v2, 0x12492492

    if-ne v1, v2, :cond_43

    and-int/lit16 v0, v0, 0x93

    const/16 v1, 0x92

    if-eq v0, v1, :cond_42

    goto :goto_31

    :cond_42
    const/4 v0, 0x0

    goto :goto_32

    :cond_43
    :goto_31
    const/4 v0, 0x1

    :goto_32
    and-int/lit8 v1, v6, 0x1

    invoke-interface {v5, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    move-result v0

    if-eqz v0, :cond_67

    invoke-interface {v5}, Landroidx/compose/runtime/h0;->u0()V

    and-int/lit8 v0, p24, 0x1

    const v1, -0xe001

    if-eqz v0, :cond_49

    invoke-interface {v5}, Landroidx/compose/runtime/h0;->H()Z

    move-result v0

    if-eqz v0, :cond_44

    goto :goto_33

    .line 2
    :cond_44
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->E()V

    and-int/lit8 v0, v3, 0x8

    if-eqz v0, :cond_45

    and-int/lit16 v6, v6, -0x1c01

    :cond_45
    and-int/lit8 v0, v3, 0x10

    if-eqz v0, :cond_46

    and-int/2addr v6, v1

    :cond_46
    and-int/lit16 v0, v3, 0x4000

    if-eqz v0, :cond_47

    and-int v44, v44, v1

    :cond_47
    and-int v0, v3, v31

    if-eqz v0, :cond_48

    const v0, -0x70000001

    and-int v44, v44, v0

    :cond_48
    move-object/from16 v19, p7

    move-object/from16 v20, p8

    move-object/from16 v21, p9

    move-object/from16 v22, p10

    move-object/from16 v23, p11

    move-object/from16 v25, p13

    move/from16 v30, p14

    move/from16 v31, p15

    move-object/from16 v27, p16

    move-object/from16 v28, p17

    move-object/from16 v29, p18

    move-object/from16 v32, p19

    move-object/from16 v24, p21

    move-object/from16 v0, p22

    move v14, v7

    move-object/from16 v16, v10

    move-object/from16 v17, v11

    move-object v10, v12

    move-object/from16 v18, v15

    move/from16 v1, v44

    move/from16 v11, p12

    move-object/from16 v12, p20

    goto/16 :goto_44

    :cond_49
    :goto_33
    if-eqz v9, :cond_4a

    .line 3
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    move-object v12, v0

    :cond_4a
    if-eqz v14, :cond_4b

    const/4 v7, 0x1

    :cond_4b
    and-int/lit8 v0, v3, 0x8

    if-eqz v0, :cond_4c

    .line 4
    invoke-static {}, Landroidx/compose/material3/q50;->I()Landroidx/compose/runtime/g6;

    move-result-object v0

    .line 5
    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/compose/ui/text/v4;

    and-int/lit16 v6, v6, -0x1c01

    move-object v8, v0

    :cond_4c
    and-int/lit8 v0, v3, 0x10

    if-eqz v0, :cond_4d

    .line 6
    new-instance v45, Landroidx/compose/material3/v40$b;

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v46, 0x0

    const/16 v49, 0x7

    const/16 v50, 0x0

    invoke-direct/range {v45 .. v50}, Landroidx/compose/material3/v40$b;-><init>(ZLandroidx/compose/ui/e$b;Landroidx/compose/ui/e$b;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    and-int v0, v6, v1

    move v6, v0

    move-object/from16 v10, v45

    :cond_4d
    if-eqz v23, :cond_4e

    const/4 v11, 0x0

    :cond_4e
    if-eqz v28, :cond_4f

    const/4 v15, 0x0

    :cond_4f
    if-eqz v41, :cond_50

    const/4 v2, 0x0

    goto :goto_34

    :cond_50
    move-object/from16 v2, p7

    :goto_34
    if-eqz v37, :cond_51

    const/4 v9, 0x0

    goto :goto_35

    :cond_51
    move-object/from16 v9, p8

    :goto_35
    if-eqz v39, :cond_52

    const/4 v14, 0x0

    goto :goto_36

    :cond_52
    move-object/from16 v14, p9

    :goto_36
    if-eqz v40, :cond_53

    const/16 v20, 0x0

    goto :goto_37

    :cond_53
    move-object/from16 v20, p10

    :goto_37
    if-eqz v42, :cond_54

    const/16 v23, 0x0

    goto :goto_38

    :cond_54
    move-object/from16 v23, p11

    :goto_38
    if-eqz v43, :cond_55

    const/16 v24, 0x0

    goto :goto_39

    :cond_55
    move/from16 v24, p12

    :goto_39
    if-eqz v16, :cond_56

    const/16 v16, 0x0

    goto :goto_3a

    :cond_56
    move-object/from16 v16, p13

    :goto_3a
    and-int/lit16 v0, v3, 0x4000

    if-eqz v0, :cond_57

    .line 7
    sget-object v0, Landroidx/compose/foundation/text/input/u;->b:Landroidx/compose/foundation/text/input/u$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Landroidx/compose/foundation/text/input/u;->b()I

    move-result v0

    and-int v44, v44, v1

    goto :goto_3b

    :cond_57
    move/from16 v0, p14

    :goto_3b
    if-eqz v18, :cond_58

    const/16 v1, 0x2022

    goto :goto_3c

    :cond_58
    move/from16 v1, p15

    :goto_3c
    if-eqz v19, :cond_59

    .line 9
    sget-object v18, Landroidx/compose/material3/dw;->a:Landroidx/compose/foundation/text/m5;

    goto :goto_3d

    :cond_59
    move-object/from16 v18, p16

    :goto_3d
    if-eqz v21, :cond_5a

    const/16 v19, 0x0

    goto :goto_3e

    :cond_5a
    move-object/from16 v19, p17

    :goto_3e
    if-eqz v22, :cond_5b

    const/16 v21, 0x0

    goto :goto_3f

    :cond_5b
    move-object/from16 v21, p18

    :goto_3f
    and-int v22, v3, v31

    const/4 v4, 0x6

    move/from16 p2, v0

    if-eqz v22, :cond_5c

    .line 10
    sget-object v0, Landroidx/compose/material3/n40;->a:Landroidx/compose/material3/n40;

    invoke-virtual {v0, v5, v4}, Landroidx/compose/material3/n40;->A(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    move-result-object v0

    const v22, -0x70000001

    and-int v22, v44, v22

    move/from16 v44, v22

    goto :goto_40

    :cond_5c
    move-object/from16 v0, p19

    :goto_40
    and-int v22, v3, v29

    move-object/from16 p3, v0

    if-eqz v22, :cond_5d

    .line 11
    sget-object v0, Landroidx/compose/material3/n40;->a:Landroidx/compose/material3/n40;

    invoke-virtual {v0, v5, v4}, Landroidx/compose/material3/n40;->j(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/j40;

    move-result-object v0

    goto :goto_41

    :cond_5d
    move-object/from16 v0, p20

    :goto_41
    const/high16 v4, 0x200000

    and-int/2addr v4, v3

    if-eqz v4, :cond_60

    if-eqz v11, :cond_5f

    .line 12
    instance-of v4, v10, Landroidx/compose/material3/v40$a;

    if-eqz v4, :cond_5e

    goto :goto_42

    .line 13
    :cond_5e
    sget-object v4, Landroidx/compose/material3/n40;->a:Landroidx/compose/material3/n40;

    const/16 v22, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0xf

    const/16 v29, 0x0

    move-object/from16 p4, v4

    move/from16 p7, v22

    move/from16 p8, v25

    move/from16 p5, v26

    move/from16 p6, v27

    move/from16 p9, v28

    move-object/from16 p10, v29

    invoke-static/range {p4 .. p10}, Landroidx/compose/material3/n40;->m(Landroidx/compose/material3/n40;FFFFILjava/lang/Object;)Landroidx/compose/foundation/layout/g8;

    move-result-object v4

    goto :goto_43

    .line 14
    :cond_5f
    :goto_42
    sget-object v4, Landroidx/compose/material3/n40;->a:Landroidx/compose/material3/n40;

    const/16 v22, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0xf

    const/16 v29, 0x0

    move-object/from16 p4, v4

    move/from16 p7, v22

    move/from16 p8, v25

    move/from16 p5, v26

    move/from16 p6, v27

    move/from16 p9, v28

    move-object/from16 p10, v29

    invoke-static/range {p4 .. p10}, Landroidx/compose/material3/n40;->o(Landroidx/compose/material3/n40;FFFFILjava/lang/Object;)Landroidx/compose/foundation/layout/g8;

    move-result-object v4

    goto :goto_43

    :cond_60
    move-object/from16 v4, p21

    :goto_43
    move/from16 v30, p2

    move-object/from16 v32, p3

    move/from16 v31, v1

    if-eqz v17, :cond_61

    move-object/from16 v17, v11

    move-object/from16 v25, v16

    move-object/from16 v27, v18

    move-object/from16 v28, v19

    move-object/from16 v22, v20

    move-object/from16 v29, v21

    move/from16 v11, v24

    move/from16 v1, v44

    move-object/from16 v19, v2

    move-object/from16 v24, v4

    move-object/from16 v20, v9

    move-object/from16 v16, v10

    move-object v10, v12

    move-object/from16 v21, v14

    move-object/from16 v18, v15

    move-object v12, v0

    move v14, v7

    const/4 v0, 0x0

    goto :goto_44

    :cond_61
    move-object/from16 v17, v11

    move-object/from16 v25, v16

    move-object/from16 v27, v18

    move-object/from16 v28, v19

    move-object/from16 v22, v20

    move-object/from16 v29, v21

    move/from16 v11, v24

    move/from16 v1, v44

    move-object/from16 v19, v2

    move-object/from16 v24, v4

    move-object/from16 v20, v9

    move-object/from16 v16, v10

    move-object v10, v12

    move-object/from16 v21, v14

    move-object/from16 v18, v15

    move-object v12, v0

    move v14, v7

    move-object/from16 v0, p22

    .line 15
    :goto_44
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->i0()V

    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v2

    if-eqz v2, :cond_62

    const-string v2, "androidx.compose.material3.SecureTextField (SecureTextField.kt:155)"

    const v4, 0x4629a2ee

    invoke-static {v4, v6, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    :cond_62
    if-nez v0, :cond_64

    const v1, -0x18a074f3

    .line 16
    invoke-interface {v5, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 17
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v1

    .line 18
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v2

    if-ne v1, v2, :cond_63

    .line 19
    invoke-static {}, Landroidx/compose/foundation/interaction/i;->a()Landroidx/compose/foundation/interaction/j;

    move-result-object v1

    .line 20
    invoke-interface {v5, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 21
    :cond_63
    check-cast v1, Landroidx/compose/foundation/interaction/j;

    invoke-interface {v5}, Landroidx/compose/runtime/h0;->J()V

    move-object v15, v1

    goto :goto_45

    :cond_64
    const v1, 0x624d650a

    invoke-interface {v5, v1}, Landroidx/compose/runtime/h0;->N(I)V

    invoke-interface {v5}, Landroidx/compose/runtime/h0;->J()V

    move-object v15, v0

    :goto_45
    const v1, 0x624d7ce8

    .line 22
    invoke-interface {v5, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 23
    invoke-virtual {v8}, Landroidx/compose/ui/text/v4;->t()J

    move-result-wide v1

    const-wide/16 v6, 0x10

    cmp-long v4, v1, v6

    if-eqz v4, :cond_65

    :goto_46
    move-wide/from16 v36, v1

    goto :goto_47

    :cond_65
    const/4 v1, 0x0

    .line 24
    invoke-static {v15, v5, v1}, Landroidx/compose/foundation/interaction/d;->a(Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    move-result-object v1

    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    .line 25
    invoke-virtual {v12, v14, v11, v1}, Landroidx/compose/material3/j40;->f0(ZZZ)J

    move-result-wide v1

    goto :goto_46

    .line 26
    :goto_47
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->J()V

    .line 27
    new-instance v35, Landroidx/compose/ui/text/v4;

    const/16 v63, 0x0

    const/16 v64, 0x0

    const-wide/16 v38, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const-wide/16 v45, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const-wide/16 v50, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const/16 v55, 0x0

    const/16 v56, 0x0

    const-wide/16 v57, 0x0

    const/16 v59, 0x0

    const/16 v60, 0x0

    const/16 v61, 0x0

    const/16 v62, 0x0

    const v65, 0xfffffe

    const/16 v66, 0x0

    invoke-direct/range {v35 .. v66}, Landroidx/compose/ui/text/v4;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object/from16 v1, v35

    invoke-virtual {v8, v1}, Landroidx/compose/ui/text/v4;->e0(Landroidx/compose/ui/text/v4;)Landroidx/compose/ui/text/v4;

    move-result-object v26

    .line 28
    invoke-static {}, Landroidx/compose/foundation/text/selection/x5;->c()Landroidx/compose/runtime/g6;

    move-result-object v1

    invoke-virtual {v12}, Landroidx/compose/material3/j40;->M()Landroidx/compose/foundation/text/selection/v5;

    move-result-object v2

    .line 29
    invoke-virtual {v1, v2}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    move-result-object v1

    .line 30
    new-instance v9, Landroidx/compose/material3/dw$b;

    invoke-direct/range {v9 .. v32}, Landroidx/compose/material3/dw$b;-><init>(Landroidx/compose/ui/g0;ZLandroidx/compose/material3/j40;Landroidx/compose/foundation/text/input/q;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material3/v40;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/text/input/c;Landroidx/compose/ui/text/v4;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Lkotlin/jvm/functions/Function2;ICLandroidx/compose/ui/graphics/j5;)V

    const/16 v2, 0x36

    const v4, -0x7b8e59d2

    const/4 v6, 0x1

    invoke-static {v4, v6, v9, v5, v2}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    move-result-object v2

    sget v4, Landroidx/compose/runtime/h6;->i:I

    or-int/lit8 v4, v4, 0x30

    invoke-static {v1, v2, v5, v4}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v1

    if-eqz v1, :cond_66

    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    :cond_66
    move-object v4, v8

    move-object v2, v10

    move v13, v11

    move v3, v14

    move-object/from16 v6, v17

    move-object/from16 v7, v18

    move-object/from16 v8, v19

    move-object/from16 v9, v20

    move-object/from16 v10, v21

    move-object/from16 v11, v22

    move-object/from16 v22, v24

    move-object/from16 v14, v25

    move-object/from16 v17, v27

    move-object/from16 v18, v28

    move-object/from16 v19, v29

    move/from16 v15, v30

    move-object/from16 v20, v32

    move-object/from16 v21, v12

    move-object/from16 v12, v23

    move-object/from16 v23, v0

    move-object v0, v5

    move-object/from16 v5, v16

    move/from16 v16, v31

    goto :goto_48

    .line 31
    :cond_67
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->E()V

    move-object/from16 v9, p8

    move/from16 v13, p12

    move-object/from16 v14, p13

    move/from16 v16, p15

    move-object/from16 v17, p16

    move-object/from16 v18, p17

    move-object/from16 v19, p18

    move-object/from16 v20, p19

    move-object/from16 v21, p20

    move-object/from16 v22, p21

    move-object/from16 v23, p22

    move-object v0, v5

    move v3, v7

    move-object v4, v8

    move-object v5, v10

    move-object v6, v11

    move-object v2, v12

    move-object v7, v15

    move-object/from16 v8, p7

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move/from16 v15, p14

    .line 32
    :goto_48
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    move-result-object v28

    if-eqz v28, :cond_68

    new-instance v0, Landroidx/compose/material3/bw;

    move-object/from16 v1, p0

    move/from16 v24, p24

    move/from16 v25, p25

    move/from16 v26, p26

    move/from16 v27, p27

    invoke-direct/range {v0 .. v27}, Landroidx/compose/material3/bw;-><init>(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Landroidx/compose/material3/v40;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;IIII)V

    move-object/from16 v1, v28

    check-cast v1, Landroidx/compose/runtime/m6;

    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    :cond_68
    return-void
.end method

.method private static final f(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Landroidx/compose/material3/v40;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;IIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 29

    .prologue
    .line 1
    or-int/lit8 v0, p23, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v25

    .line 7
    invoke-static/range {p24 .. p24}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v26

    .line 11
    invoke-static/range {p25 .. p25}, Landroidx/compose/runtime/n6;->a(I)I

    .line 14
    move-result v27

    .line 15
    move-object/from16 v1, p0

    .line 17
    move-object/from16 v2, p1

    .line 19
    move/from16 v3, p2

    .line 21
    move-object/from16 v4, p3

    .line 23
    move-object/from16 v5, p4

    .line 25
    move-object/from16 v6, p5

    .line 27
    move-object/from16 v7, p6

    .line 29
    move-object/from16 v8, p7

    .line 31
    move-object/from16 v9, p8

    .line 33
    move-object/from16 v10, p9

    .line 35
    move-object/from16 v11, p10

    .line 37
    move-object/from16 v12, p11

    .line 39
    move/from16 v13, p12

    .line 41
    move-object/from16 v14, p13

    .line 43
    move/from16 v15, p14

    .line 45
    move/from16 v16, p15

    .line 47
    move-object/from16 v17, p16

    .line 49
    move-object/from16 v18, p17

    .line 51
    move-object/from16 v19, p18

    .line 53
    move-object/from16 v20, p19

    .line 55
    move-object/from16 v21, p20

    .line 57
    move-object/from16 v22, p21

    .line 59
    move-object/from16 v23, p22

    .line 61
    move/from16 v28, p26

    .line 63
    move-object/from16 v24, p27

    .line 65
    invoke-static/range {v1 .. v28}, Landroidx/compose/material3/dw;->e(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/text/v4;Landroidx/compose/material3/v40;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;ICLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;IIII)V

    .line 68
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    return-object v0
.end method
