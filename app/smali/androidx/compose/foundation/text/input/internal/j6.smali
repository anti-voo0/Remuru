.class public final Landroidx/compose/foundation/text/input/internal/j6;
.super Landroidx/compose/ui/node/m;
.source "TextFieldDecoratorModifier.kt"

# interfaces
.implements Landroidx/compose/ui/node/t;
.implements Landroidx/compose/ui/platform/f3;
.implements Landroidx/compose/ui/node/k2;
.implements Landroidx/compose/ui/node/v;
.implements Landroidx/compose/ui/node/f2;
.implements Landroidx/compose/ui/input/key/h;
.implements Landroidx/compose/ui/node/h;
.implements Landroidx/compose/ui/modifier/j;
.implements Landroidx/compose/ui/node/s1;
.implements Landroidx/compose/ui/node/f0;
.implements Landroidx/compose/ui/focus/g0;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextFieldDecoratorModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDecoratorModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldDecoratorModifierNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldState\n+ 5 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n*L\n1#1,900:1\n85#2:901\n117#2,2:902\n1#3:904\n333#4,7:905\n341#4,3:920\n344#4:930\n280#5,8:912\n289#5,7:923\n*S KotlinDebug\n*F\n+ 1 TextFieldDecoratorModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldDecoratorModifierNode\n*L\n411#1:901\n411#1:902,2\n235#1:905,7\n235#1:920,3\n235#1:930\n235#1:912,8\n235#1:923,7\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0096\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008F\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\r*\u0002\u00b5\u0001\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\u00082\u00020\t2\u00020\n2\u00020\u000b2\u00020\u000cBs\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010\u001c\u001a\u00020\u0015\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010\u001f\u001a\u00020\u0015\u0012\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 \u00a2\u0006\u0004\u0008#\u0010$J\u0010\u0010%\u001a\u00020!H\u0082@\u00a2\u0006\u0004\u0008%\u0010&J\u000f\u0010\'\u001a\u00020!H\u0002\u00a2\u0006\u0004\u0008\'\u0010(J\u000f\u0010)\u001a\u00020!H\u0002\u00a2\u0006\u0004\u0008)\u0010(J\u000f\u0010*\u001a\u00020!H\u0002\u00a2\u0006\u0004\u0008*\u0010(J\u000f\u0010+\u001a\u00020!H\u0002\u00a2\u0006\u0004\u0008+\u0010(J\u0017\u0010-\u001a\u00020!2\u0006\u0010,\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008-\u0010.J\u000f\u0010/\u001a\u00020!H\u0002\u00a2\u0006\u0004\u0008/\u0010(J\u000f\u00101\u001a\u000200H\u0002\u00a2\u0006\u0004\u00081\u00102J\u000f\u00103\u001a\u00020!H\u0002\u00a2\u0006\u0004\u00083\u0010(J\u0017\u00106\u001a\u00020\u00152\u0006\u00105\u001a\u000204H\u0002\u00a2\u0006\u0004\u00086\u00107J\u0017\u00108\u001a\u00020\u00152\u0006\u00105\u001a\u000204H\u0002\u00a2\u0006\u0004\u00088\u00107J\u0013\u0010:\u001a\u00020!*\u000209H\u0016\u00a2\u0006\u0004\u0008:\u0010;Jy\u0010<\u001a\u00020!2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00152\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 \u00a2\u0006\u0004\u0008<\u0010$J\u0013\u0010>\u001a\u00020!*\u00020=H\u0016\u00a2\u0006\u0004\u0008>\u0010?J\u0017\u0010B\u001a\u00020!2\u0006\u0010A\u001a\u00020@H\u0016\u00a2\u0006\u0004\u0008B\u0010CJ\u000f\u0010D\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008D\u0010(J\u000f\u0010E\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008E\u0010(J\u0017\u0010H\u001a\u00020!2\u0006\u0010G\u001a\u00020FH\u0016\u00a2\u0006\u0004\u0008H\u0010IJ\'\u0010P\u001a\u00020!2\u0006\u0010K\u001a\u00020J2\u0006\u0010M\u001a\u00020L2\u0006\u0010O\u001a\u00020NH\u0016\u00a2\u0006\u0004\u0008P\u0010QJ\u000f\u0010R\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008R\u0010(J\u0017\u0010U\u001a\u00020\u00152\u0006\u0010T\u001a\u00020SH\u0016\u00a2\u0006\u0004\u0008U\u0010VJ\u0017\u0010W\u001a\u00020\u00152\u0006\u0010T\u001a\u00020SH\u0016\u00a2\u0006\u0004\u0008W\u0010VJ\u000f\u0010X\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008X\u0010(J\u0017\u0010Y\u001a\u00020!2\u0006\u0010G\u001a\u00020FH\u0016\u00a2\u0006\u0004\u0008Y\u0010IJ\u0017\u0010[\u001a\u00020!2\u0006\u0010Z\u001a\u00020NH\u0016\u00a2\u0006\u0004\u0008[\u0010\\R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008]\u0010^\u001a\u0004\u0008_\u0010`\"\u0004\u0008a\u0010bR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008c\u0010d\u001a\u0004\u0008e\u0010f\"\u0004\u0008g\u0010hR\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008i\u0010j\u001a\u0004\u0008k\u0010l\"\u0004\u0008m\u0010nR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008o\u0010p\u001a\u0004\u0008q\u0010r\"\u0004\u0008s\u0010tR\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008[\u0010u\u001a\u0004\u0008v\u0010w\"\u0004\u0008x\u0010.R\"\u0010\u0017\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008y\u0010u\u001a\u0004\u0008z\u0010w\"\u0004\u0008{\u0010.R$\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0014\n\u0004\u0008|\u0010}\u001a\u0004\u0008~\u0010\u007f\"\u0006\u0008\u0080\u0001\u0010\u0081\u0001R*\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u0082\u0001\u0010\u0083\u0001\u001a\u0006\u0008\u0084\u0001\u0010\u0085\u0001\"\u0006\u0008\u0086\u0001\u0010\u0087\u0001R%\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\u0008\u0088\u0001\u0010u\u001a\u0005\u0008\u0089\u0001\u0010w\"\u0005\u0008\u008a\u0001\u0010.R(\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u008b\u0001\u0010\u008c\u0001\u001a\u0006\u0008\u008d\u0001\u0010\u008e\u0001\"\u0006\u0008\u008f\u0001\u0010\u0090\u0001R%\u0010\u001f\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\u0008\u0091\u0001\u0010u\u001a\u0005\u0008\u0092\u0001\u0010w\"\u0005\u0008\u0093\u0001\u0010.R0\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u0094\u0001\u0010\u0095\u0001\u001a\u0006\u0008\u0096\u0001\u0010\u0097\u0001\"\u0006\u0008\u0098\u0001\u0010\u0099\u0001R\u0018\u0010\u009d\u0001\u001a\u00030\u009a\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009b\u0001\u0010\u009c\u0001R\u0018\u0010\u00a1\u0001\u001a\u00030\u009e\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009f\u0001\u0010\u00a0\u0001R\u001b\u0010\u00a4\u0001\u001a\u0005\u0018\u00010\u00a2\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008Y\u0010\u00a3\u0001R\u0018\u0010\u00a8\u0001\u001a\u00030\u00a5\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00a6\u0001\u0010\u00a7\u0001R\u001c\u0010\u00ac\u0001\u001a\u0005\u0018\u00010\u00a9\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00aa\u0001\u0010\u00ab\u0001R\u001c\u0010\u00b0\u0001\u001a\u0005\u0018\u00010\u00ad\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00ae\u0001\u0010\u00af\u0001R\u0018\u0010\u00b4\u0001\u001a\u00030\u00b1\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b2\u0001\u0010\u00b3\u0001R\u0018\u0010\u00b8\u0001\u001a\u00030\u00b5\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b6\u0001\u0010\u00b7\u0001R\u0018\u0010\u00bc\u0001\u001a\u00030\u00b9\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00ba\u0001\u0010\u00bb\u0001R\u001c\u0010\u00be\u0001\u001a\u0005\u0018\u00010\u00ad\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00bd\u0001\u0010\u00af\u0001R \u0010\u00c2\u0001\u001a\u000c\u0012\u0007\u0012\u0005\u0018\u00010\u00c0\u00010\u00bf\u00018\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008u\u0010\u00c1\u0001R1\u0010\u00c8\u0001\u001a\u00020\u00152\u0007\u0010\u00c3\u0001\u001a\u00020\u00158B@BX\u0082\u008e\u0002\u00a2\u0006\u0016\n\u0006\u0008\u00c4\u0001\u0010\u00c5\u0001\u001a\u0005\u0008\u00c6\u0001\u0010w\"\u0005\u0008\u00c7\u0001\u0010.R\u0016\u0010\u00ca\u0001\u001a\u00020\u00158BX\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00c9\u0001\u0010wR\u0016\u0010\u00cc\u0001\u001a\u00020\u00158VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00cb\u0001\u0010w\u00a8\u0006\u00cd\u0001"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/j6;",
        "Landroidx/compose/ui/node/m;",
        "Landroidx/compose/ui/node/t;",
        "Landroidx/compose/ui/platform/f3;",
        "Landroidx/compose/ui/node/k2;",
        "Landroidx/compose/ui/node/v;",
        "Landroidx/compose/ui/node/f2;",
        "Landroidx/compose/ui/input/key/h;",
        "Landroidx/compose/ui/node/h;",
        "Landroidx/compose/ui/modifier/j;",
        "Landroidx/compose/ui/node/s1;",
        "Landroidx/compose/ui/node/f0;",
        "Landroidx/compose/ui/focus/g0;",
        "Landroidx/compose/foundation/text/input/internal/n7;",
        "textFieldState",
        "Landroidx/compose/foundation/text/input/internal/d7;",
        "textLayoutState",
        "Landroidx/compose/foundation/text/input/internal/selection/a0;",
        "textFieldSelectionState",
        "Landroidx/compose/foundation/text/input/c;",
        "filter",
        "",
        "enabled",
        "readOnly",
        "Landroidx/compose/foundation/text/m5;",
        "keyboardOptions",
        "Landroidx/compose/foundation/text/input/f;",
        "keyboardActionHandler",
        "singleLine",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "isPassword",
        "Lkotlinx/coroutines/flow/h0;",
        "",
        "stylusHandwritingTrigger",
        "<init>",
        "(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/c;ZZLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;ZLandroidx/compose/foundation/interaction/j;ZLkotlinx/coroutines/flow/h0;)V",
        "Nd",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Ud",
        "()V",
        "Rd",
        "me",
        "bd",
        "fromTap",
        "je",
        "(Z)V",
        "pd",
        "Landroidx/compose/ui/platform/v4;",
        "Vd",
        "()Landroidx/compose/ui/platform/v4;",
        "xd",
        "Landroidx/compose/ui/text/input/t;",
        "imeAction",
        "Pd",
        "(I)Z",
        "od",
        "Landroidx/compose/ui/graphics/drawscope/c;",
        "S",
        "(Landroidx/compose/ui/graphics/drawscope/c;)V",
        "ke",
        "Landroidx/compose/ui/semantics/k0;",
        "w0",
        "(Landroidx/compose/ui/semantics/k0;)V",
        "Landroidx/compose/ui/focus/c0;",
        "focusProperties",
        "u9",
        "(Landroidx/compose/ui/focus/c0;)V",
        "Pb",
        "Qb",
        "Landroidx/compose/ui/layout/j0;",
        "coordinates",
        "t0",
        "(Landroidx/compose/ui/layout/j0;)V",
        "Landroidx/compose/ui/input/pointer/s;",
        "pointerEvent",
        "Landroidx/compose/ui/input/pointer/u;",
        "pass",
        "Landroidx/compose/ui/unit/v;",
        "bounds",
        "f7",
        "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V",
        "s4",
        "Landroidx/compose/ui/input/key/c;",
        "event",
        "p3",
        "(Landroid/view/KeyEvent;)Z",
        "G9",
        "X7",
        "G",
        "size",
        "w",
        "(J)V",
        "s",
        "Landroidx/compose/foundation/text/input/internal/n7;",
        "Jd",
        "()Landroidx/compose/foundation/text/input/internal/n7;",
        "he",
        "(Landroidx/compose/foundation/text/input/internal/n7;)V",
        "t",
        "Landroidx/compose/foundation/text/input/internal/d7;",
        "Kd",
        "()Landroidx/compose/foundation/text/input/internal/d7;",
        "ie",
        "(Landroidx/compose/foundation/text/input/internal/d7;)V",
        "u",
        "Landroidx/compose/foundation/text/input/internal/selection/a0;",
        "Id",
        "()Landroidx/compose/foundation/text/input/internal/selection/a0;",
        "ge",
        "(Landroidx/compose/foundation/text/input/internal/selection/a0;)V",
        "v",
        "Landroidx/compose/foundation/text/input/c;",
        "Bd",
        "()Landroidx/compose/foundation/text/input/c;",
        "Yd",
        "(Landroidx/compose/foundation/text/input/c;)V",
        "Z",
        "Ad",
        "()Z",
        "Xd",
        "x",
        "Fd",
        "de",
        "y",
        "Landroidx/compose/foundation/text/m5;",
        "Ed",
        "()Landroidx/compose/foundation/text/m5;",
        "be",
        "(Landroidx/compose/foundation/text/m5;)V",
        "z",
        "Landroidx/compose/foundation/text/input/f;",
        "Dd",
        "()Landroidx/compose/foundation/text/input/f;",
        "ae",
        "(Landroidx/compose/foundation/text/input/f;)V",
        "A",
        "Gd",
        "ee",
        "B",
        "Landroidx/compose/foundation/interaction/j;",
        "Cd",
        "()Landroidx/compose/foundation/interaction/j;",
        "Zd",
        "(Landroidx/compose/foundation/interaction/j;)V",
        "C",
        "Md",
        "ce",
        "D",
        "Lkotlinx/coroutines/flow/h0;",
        "Hd",
        "()Lkotlinx/coroutines/flow/h0;",
        "fe",
        "(Lkotlinx/coroutines/flow/h0;)V",
        "Landroidx/compose/foundation/e3;",
        "E",
        "Landroidx/compose/foundation/e3;",
        "focusableNode",
        "Landroidx/compose/ui/input/pointer/c1;",
        "F",
        "Landroidx/compose/ui/input/pointer/c1;",
        "pointerInputNode",
        "Landroidx/compose/foundation/text/input/internal/j1$a;",
        "Landroidx/compose/foundation/text/input/internal/j1$a;",
        "dragEnterEvent",
        "Landroidx/compose/ui/draganddrop/k;",
        "H",
        "Landroidx/compose/ui/draganddrop/k;",
        "dragAndDropNode",
        "Landroidx/compose/ui/platform/s5;",
        "I",
        "Landroidx/compose/ui/platform/s5;",
        "windowInfo",
        "Lkotlinx/coroutines/m2;",
        "L",
        "Lkotlinx/coroutines/m2;",
        "toolbarAndHandlesVisibilityObserverJob",
        "Landroidx/compose/foundation/text/input/internal/s6;",
        "M",
        "Landroidx/compose/foundation/text/input/internal/s6;",
        "textFieldKeyEventHandler",
        "androidx/compose/foundation/text/input/internal/j6$f",
        "Q",
        "Landroidx/compose/foundation/text/input/internal/j6$f;",
        "keyboardActionScope",
        "Landroidx/compose/foundation/text/input/internal/q;",
        "X",
        "Lkotlin/jvm/functions/Function1;",
        "clipboardKeyCommandsHandler",
        "Y",
        "inputSessionJob",
        "Lkotlin/Function0;",
        "Landroidx/compose/foundation/content/internal/c;",
        "Lkotlin/jvm/functions/Function0;",
        "receiveContentConfigurationProvider",
        "<set-?>",
        "p0",
        "Landroidx/compose/runtime/e5;",
        "zd",
        "Wd",
        "autofillHighlightOn",
        "Ld",
        "isFocused",
        "W5",
        "shouldMergeDescendantSemantics",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTextFieldDecoratorModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDecoratorModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldDecoratorModifierNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldState\n+ 5 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n*L\n1#1,900:1\n85#2:901\n117#2,2:902\n1#3:904\n333#4,7:905\n341#4,3:920\n344#4:930\n280#5,8:912\n289#5,7:923\n*S KotlinDebug\n*F\n+ 1 TextFieldDecoratorModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldDecoratorModifierNode\n*L\n411#1:901\n411#1:902,2\n235#1:905,7\n235#1:920,3\n235#1:930\n235#1:912,8\n235#1:923,7\n*E\n"
    }
.end annotation


# static fields
.field public static final p1:I = 0x8


# instance fields
.field private A:Z

.field private B:Landroidx/compose/foundation/interaction/j;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private C:Z

.field private D:Lkotlinx/coroutines/flow/h0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/h0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final E:Landroidx/compose/foundation/e3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final F:Landroidx/compose/ui/input/pointer/c1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private G:Landroidx/compose/foundation/text/input/internal/j1$a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final H:Landroidx/compose/ui/draganddrop/k;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private I:Landroidx/compose/ui/platform/s5;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private L:Lkotlinx/coroutines/m2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final M:Landroidx/compose/foundation/text/input/internal/s6;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final Q:Landroidx/compose/foundation/text/input/internal/j6$f;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final X:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/text/b5;",
            "+",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private Y:Lkotlinx/coroutines/m2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final Z:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/foundation/content/internal/c;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final p0:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private s:Landroidx/compose/foundation/text/input/internal/n7;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private t:Landroidx/compose/foundation/text/input/internal/d7;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private u:Landroidx/compose/foundation/text/input/internal/selection/a0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private v:Landroidx/compose/foundation/text/input/c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private w:Z

.field private x:Z

.field private y:Landroidx/compose/foundation/text/m5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private z:Landroidx/compose/foundation/text/input/f;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/c;ZZLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;ZLandroidx/compose/foundation/interaction/j;ZLkotlinx/coroutines/flow/h0;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/input/internal/n7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/text/input/internal/d7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/text/input/internal/selection/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/text/input/c;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/text/m5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/text/input/f;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p12    # Lkotlinx/coroutines/flow/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/internal/n7;",
            "Landroidx/compose/foundation/text/input/internal/d7;",
            "Landroidx/compose/foundation/text/input/internal/selection/a0;",
            "Landroidx/compose/foundation/text/input/c;",
            "ZZ",
            "Landroidx/compose/foundation/text/m5;",
            "Landroidx/compose/foundation/text/input/f;",
            "Z",
            "Landroidx/compose/foundation/interaction/j;",
            "Z",
            "Lkotlinx/coroutines/flow/h0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/m;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->s:Landroidx/compose/foundation/text/input/internal/n7;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/j6;->t:Landroidx/compose/foundation/text/input/internal/d7;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/j6;->u:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/text/input/internal/j6;->v:Landroidx/compose/foundation/text/input/c;

    .line 12
    iput-boolean p5, p0, Landroidx/compose/foundation/text/input/internal/j6;->w:Z

    .line 14
    iput-boolean p6, p0, Landroidx/compose/foundation/text/input/internal/j6;->x:Z

    .line 16
    iput-object p7, p0, Landroidx/compose/foundation/text/input/internal/j6;->y:Landroidx/compose/foundation/text/m5;

    .line 18
    iput-object p8, p0, Landroidx/compose/foundation/text/input/internal/j6;->z:Landroidx/compose/foundation/text/input/f;

    .line 20
    iput-boolean p9, p0, Landroidx/compose/foundation/text/input/internal/j6;->A:Z

    .line 22
    iput-object p10, p0, Landroidx/compose/foundation/text/input/internal/j6;->B:Landroidx/compose/foundation/interaction/j;

    .line 24
    iput-boolean p11, p0, Landroidx/compose/foundation/text/input/internal/j6;->C:Z

    .line 26
    iput-object p12, p0, Landroidx/compose/foundation/text/input/internal/j6;->D:Lkotlinx/coroutines/flow/h0;

    .line 28
    new-instance p1, Landroidx/compose/foundation/text/input/internal/n5;

    .line 30
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/input/internal/n5;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 33
    invoke-virtual {p3, p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->k1(Lkotlin/jvm/functions/Function0;)V

    .line 36
    new-instance p2, Landroidx/compose/foundation/e3;

    .line 38
    iget-object p3, p0, Landroidx/compose/foundation/text/input/internal/j6;->B:Landroidx/compose/foundation/interaction/j;

    .line 40
    new-instance p5, Landroidx/compose/foundation/text/input/internal/p5;

    .line 42
    invoke-direct {p5, p0}, Landroidx/compose/foundation/text/input/internal/p5;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 45
    const/4 p6, 0x2

    .line 46
    const/4 p7, 0x0

    .line 47
    const/4 p4, 0x0

    .line 48
    invoke-direct/range {p2 .. p7}, Landroidx/compose/foundation/e3;-><init>(Landroidx/compose/foundation/interaction/j;ILkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 51
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/j6;->E:Landroidx/compose/foundation/e3;

    .line 53
    new-instance p1, Landroidx/compose/foundation/text/input/internal/j6$i;

    .line 55
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/input/internal/j6$i;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 58
    invoke-static {p1}, Landroidx/compose/ui/input/pointer/a1;->a(Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Landroidx/compose/ui/input/pointer/c1;

    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 65
    check-cast p1, Landroidx/compose/ui/input/pointer/c1;

    .line 67
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->F:Landroidx/compose/ui/input/pointer/c1;

    .line 69
    new-instance p2, Landroidx/compose/foundation/text/input/internal/q5;

    .line 71
    invoke-direct {p2, p0}, Landroidx/compose/foundation/text/input/internal/q5;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 74
    new-instance p3, Landroidx/compose/foundation/text/input/internal/r5;

    .line 76
    invoke-direct {p3, p0}, Landroidx/compose/foundation/text/input/internal/r5;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 79
    new-instance p4, Landroidx/compose/foundation/text/input/internal/s5;

    .line 81
    invoke-direct {p4, p0}, Landroidx/compose/foundation/text/input/internal/s5;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 84
    new-instance p6, Landroidx/compose/foundation/text/input/internal/u5;

    .line 86
    invoke-direct {p6, p0}, Landroidx/compose/foundation/text/input/internal/u5;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 89
    new-instance p7, Landroidx/compose/foundation/text/input/internal/v5;

    .line 91
    invoke-direct {p7, p0}, Landroidx/compose/foundation/text/input/internal/v5;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 94
    new-instance p9, Landroidx/compose/foundation/text/input/internal/w5;

    .line 96
    invoke-direct {p9, p0}, Landroidx/compose/foundation/text/input/internal/w5;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 99
    new-instance p10, Landroidx/compose/foundation/text/input/internal/x5;

    .line 101
    invoke-direct {p10, p0}, Landroidx/compose/foundation/text/input/internal/x5;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 104
    const/16 p11, 0x48

    .line 106
    const/4 p12, 0x0

    .line 107
    const/4 p5, 0x0

    .line 108
    const/4 p8, 0x0

    .line 109
    invoke-static/range {p2 .. p12}, Landroidx/compose/foundation/text/input/internal/p6;->c(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/draganddrop/k;

    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 116
    check-cast p1, Landroidx/compose/ui/draganddrop/k;

    .line 118
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->H:Landroidx/compose/ui/draganddrop/k;

    .line 120
    new-instance p1, Landroidx/compose/foundation/text/input/internal/d;

    .line 122
    invoke-direct {p1}, Landroidx/compose/foundation/text/input/internal/s6;-><init>()V

    .line 125
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->M:Landroidx/compose/foundation/text/input/internal/s6;

    .line 127
    new-instance p1, Landroidx/compose/foundation/text/input/internal/j6$f;

    .line 129
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/input/internal/j6$f;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 132
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->Q:Landroidx/compose/foundation/text/input/internal/j6$f;

    .line 134
    new-instance p1, Landroidx/compose/foundation/text/input/internal/y5;

    .line 136
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/input/internal/y5;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 139
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->X:Lkotlin/jvm/functions/Function1;

    .line 141
    new-instance p1, Landroidx/compose/foundation/text/input/internal/o5;

    .line 143
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/input/internal/o5;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 146
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->Z:Lkotlin/jvm/functions/Function0;

    .line 148
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 150
    const/4 p2, 0x2

    .line 151
    const/4 p3, 0x0

    .line 152
    invoke-static {p1, p3, p2, p3}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 155
    move-result-object p1

    .line 156
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->p0:Landroidx/compose/runtime/e5;

    .line 158
    return-void
.end method

.method public static synthetic Ac(Landroidx/compose/foundation/text/input/internal/j6;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/j6;->Od(Landroidx/compose/foundation/text/input/internal/j6;)Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic Bc(Landroidx/compose/foundation/text/input/internal/j6;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/j6;->ld(Landroidx/compose/foundation/text/input/internal/j6;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static synthetic Cc(ZLandroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/ui/text/f;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/j6;->gd(ZLandroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/ui/text/f;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static Dc(Landroidx/compose/foundation/text/input/internal/j6;)Landroidx/compose/foundation/content/internal/c;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/content/internal/f;->d(Landroidx/compose/ui/modifier/j;)Landroidx/compose/foundation/content/internal/c;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic Ec(Landroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/ui/draganddrop/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/internal/j6;->vd(Landroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/ui/draganddrop/c;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic Fc(Landroidx/compose/foundation/text/input/internal/j6;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/j6;->kd(Landroidx/compose/foundation/text/input/internal/j6;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static Gc(Landroidx/compose/foundation/text/input/internal/j6;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->t(Landroidx/compose/ui/node/j;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic Hc(Landroidx/compose/foundation/text/input/internal/j6;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/internal/j6;->Qd(Landroidx/compose/foundation/text/input/internal/j6;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic Ic(Landroidx/compose/foundation/text/input/internal/j6;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/j6;->md(Landroidx/compose/foundation/text/input/internal/j6;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static synthetic Jc(Landroidx/compose/foundation/text/input/internal/j6;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/j6;->ed(Landroidx/compose/foundation/text/input/internal/j6;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static Kc(Landroidx/compose/foundation/text/input/internal/j6;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->t(Landroidx/compose/ui/node/j;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic Lc(Landroidx/compose/foundation/text/input/internal/j6;Z)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/internal/j6;->yd(Landroidx/compose/foundation/text/input/internal/j6;Z)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final Ld()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->E:Landroidx/compose/foundation/e3;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/e3;->K6()Landroidx/compose/ui/focus/v0;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/focus/w0;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/focus/w0;->a()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->I:Landroidx/compose/ui/platform/s5;

    .line 17
    if-eqz v0, :cond_0

    .line 19
    invoke-interface {v0}, Landroidx/compose/ui/platform/s5;->d()Z

    .line 22
    move-result v0

    .line 23
    const/4 v1, 0x1

    .line 24
    if-ne v0, v1, :cond_0

    .line 26
    return v1

    .line 27
    :cond_0
    const/4 v0, 0x0

    .line 28
    return v0
.end method

.method public static synthetic Mc(Landroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/ui/draganddrop/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/internal/j6;->sd(Landroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/ui/draganddrop/c;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic Nc(Landroidx/compose/foundation/text/input/internal/j6;Ljava/util/List;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/internal/j6;->fd(Landroidx/compose/foundation/text/input/internal/j6;Ljava/util/List;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final Nd(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/i5;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/input/internal/i5;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 6
    invoke-static {v0}, Landroidx/compose/runtime/t8;->z(Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/flow/i;

    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-static {v0, v1}, Lkotlinx/coroutines/flow/k;->j0(Lkotlinx/coroutines/flow/i;I)Lkotlinx/coroutines/flow/i;

    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0, v1}, Lkotlinx/coroutines/flow/k;->T1(Lkotlinx/coroutines/flow/i;I)Lkotlinx/coroutines/flow/i;

    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Landroidx/compose/foundation/text/input/internal/j6$g;

    .line 21
    invoke-direct {v1, p0}, Landroidx/compose/foundation/text/input/internal/j6$g;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 24
    check-cast v0, Lkotlinx/coroutines/flow/y$h;

    .line 26
    invoke-virtual {v0, v1, p1}, Lkotlinx/coroutines/flow/y$h;->collect(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 29
    move-result-object p1

    .line 30
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 32
    if-ne p1, v0, :cond_0

    .line 34
    return-object p1

    .line 35
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    return-object p1
.end method

.method public static synthetic Oc(ZLandroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/ui/autofill/b0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/j6;->cd(ZLandroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/ui/autofill/b0;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final Od(Landroidx/compose/foundation/text/input/internal/j6;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/j6;->s:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/n7;->u()Landroidx/compose/foundation/text/input/m;

    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/m;->toString()Ljava/lang/String;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static Pc(Landroidx/compose/foundation/text/input/internal/j6;I)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/j6;->Pd(I)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method private final Pd(I)Z
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/input/t;->b:Landroidx/compose/ui/text/input/t$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/text/input/t;->e()I

    .line 9
    move-result v1

    .line 10
    if-ne p1, v1, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Landroidx/compose/ui/text/input/t;->a()I

    .line 19
    move-result v0

    .line 20
    if-ne p1, v0, :cond_1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->z:Landroidx/compose/foundation/text/input/f;

    .line 25
    if-nez v0, :cond_2

    .line 27
    :goto_0
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/j6;->od(I)Z

    .line 30
    move-result p1

    .line 31
    return p1

    .line 32
    :cond_2
    if-eqz v0, :cond_3

    .line 34
    new-instance v1, Landroidx/compose/foundation/text/input/internal/a6;

    .line 36
    invoke-direct {v1, p0, p1}, Landroidx/compose/foundation/text/input/internal/a6;-><init>(Landroidx/compose/foundation/text/input/internal/j6;I)V

    .line 39
    invoke-interface {v0, v1}, Landroidx/compose/foundation/text/input/f;->a(Lkotlin/jvm/functions/Function0;)V

    .line 42
    :cond_3
    const/4 p1, 0x1

    .line 43
    return p1
.end method

.method public static synthetic Qc(Landroidx/compose/foundation/text/input/internal/j6;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/j6;->dd(Landroidx/compose/foundation/text/input/internal/j6;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method private static final Qd(Landroidx/compose/foundation/text/input/internal/j6;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/j6;->Q:Landroidx/compose/foundation/text/input/internal/j6$f;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/j6$f;->a(I)V

    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p0
.end method

.method public static synthetic Rc(Landroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/foundation/text/b5;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/internal/j6;->nd(Landroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/foundation/text/b5;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final Rd()V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->u:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 3
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/j6;->Ld()Z

    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->e1(Z)V

    .line 10
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/j6;->Ld()Z

    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->L:Lkotlinx/coroutines/m2;

    .line 19
    if-nez v0, :cond_0

    .line 21
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 24
    move-result-object v2

    .line 25
    new-instance v5, Landroidx/compose/foundation/text/input/internal/j6$h;

    .line 27
    invoke-direct {v5, p0, v1}, Landroidx/compose/foundation/text/input/internal/j6$h;-><init>(Landroidx/compose/foundation/text/input/internal/j6;Lkotlin/coroutines/Continuation;)V

    .line 30
    const/4 v6, 0x3

    .line 31
    const/4 v7, 0x0

    .line 32
    const/4 v3, 0x0

    .line 33
    const/4 v4, 0x0

    .line 34
    invoke-static/range {v2 .. v7}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->L:Lkotlinx/coroutines/m2;

    .line 40
    return-void

    .line 41
    :cond_0
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/j6;->Ld()Z

    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_2

    .line 47
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->L:Lkotlinx/coroutines/m2;

    .line 49
    if-eqz v0, :cond_1

    .line 51
    const/4 v2, 0x1

    .line 52
    invoke-static {v0, v1, v2, v1}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 55
    :cond_1
    iput-object v1, p0, Landroidx/compose/foundation/text/input/internal/j6;->L:Lkotlinx/coroutines/m2;

    .line 57
    :cond_2
    return-void
.end method

.method private static final Sc(Landroidx/compose/foundation/text/input/internal/j6;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->t(Landroidx/compose/ui/node/j;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final Sd(Landroidx/compose/foundation/text/input/internal/j6;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->y:Landroidx/compose/foundation/text/m5;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/m5;->u()I

    .line 6
    move-result v0

    .line 7
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/input/internal/j6;->Pd(I)Z

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static final synthetic Tc(Landroidx/compose/foundation/text/input/internal/j6;I)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/j6;->od(I)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final Td(Landroidx/compose/foundation/text/input/internal/j6;)Landroidx/compose/foundation/content/internal/c;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/content/internal/f;->d(Landroidx/compose/ui/modifier/j;)Landroidx/compose/foundation/content/internal/c;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic Uc(Landroidx/compose/foundation/text/input/internal/j6;)Lkotlinx/coroutines/m2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/j6;->Y:Lkotlinx/coroutines/m2;

    .line 3
    return-object p0
.end method

.method private final Ud()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->E:Landroidx/compose/foundation/e3;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->E:Landroidx/compose/foundation/e3;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/foundation/e3;->n4()Z

    .line 14
    :cond_0
    return-void
.end method

.method public static final synthetic Vc(Landroidx/compose/foundation/text/input/internal/j6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/j6;->Nd(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final Vd()Landroidx/compose/ui/platform/v4;
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/ui/platform/o1;->B()Landroidx/compose/runtime/g6;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, v0}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroidx/compose/ui/platform/v4;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    return-object v0

    .line 14
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 16
    const-string v1, "No software keyboard controller"

    .line 18
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    throw v0
.end method

.method public static final synthetic Wc(Landroidx/compose/foundation/text/input/internal/j6;I)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/j6;->Pd(I)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final Wd(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->p0:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public static final synthetic Xc(Landroidx/compose/foundation/text/input/internal/j6;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/j6;->Ud()V

    .line 4
    return-void
.end method

.method public static final synthetic Yc(Landroidx/compose/foundation/text/input/internal/j6;)Landroidx/compose/ui/platform/v4;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/j6;->Vd()Landroidx/compose/ui/platform/v4;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic Zc(Landroidx/compose/foundation/text/input/internal/j6;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/j6;->Wd(Z)V

    .line 4
    return-void
.end method

.method public static final synthetic ad(Landroidx/compose/foundation/text/input/internal/j6;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/j6;->je(Z)V

    .line 4
    return-void
.end method

.method private final bd()V
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/ui/platform/o1;->t()Landroidx/compose/runtime/g6;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, v0}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lr0/c;

    .line 11
    invoke-interface {v0}, Lr0/c;->b()I

    .line 14
    move-result v0

    .line 15
    sget-object v1, Lr0/a;->b:Lr0/a$a;

    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-static {}, Lr0/a;->b()I

    .line 23
    move-result v1

    .line 24
    if-ne v0, v1, :cond_0

    .line 26
    return-void

    .line 27
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->u:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->g1(Z)V

    .line 33
    return-void
.end method

.method private static final cd(ZLandroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/ui/autofill/b0;)Z
    .locals 6

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    invoke-interface {p2}, Landroidx/compose/ui/autofill/b0;->c()Ljava/lang/CharSequence;

    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_1

    .line 11
    iget-object p2, p1, Landroidx/compose/foundation/text/input/internal/j6;->s:Landroidx/compose/foundation/text/input/internal/n7;

    .line 13
    invoke-virtual {p2, p0}, Landroidx/compose/foundation/text/input/internal/n7;->I(Ljava/lang/CharSequence;)V

    .line 16
    :cond_1
    const/4 p0, 0x1

    .line 17
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/input/internal/j6;->Wd(Z)V

    .line 20
    invoke-virtual {p1}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 23
    move-result-object v0

    .line 24
    new-instance v3, Landroidx/compose/foundation/text/input/internal/j6$d;

    .line 26
    const/4 p2, 0x0

    .line 27
    invoke-direct {v3, p1, p2}, Landroidx/compose/foundation/text/input/internal/j6$d;-><init>(Landroidx/compose/foundation/text/input/internal/j6;Lkotlin/coroutines/Continuation;)V

    .line 30
    const/4 v4, 0x3

    .line 31
    const/4 v5, 0x0

    .line 32
    const/4 v1, 0x0

    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 37
    return p0
.end method

.method private static final dd(Landroidx/compose/foundation/text/input/internal/j6;)Z
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 4
    move-result-object v0

    .line 5
    new-instance v3, Landroidx/compose/foundation/text/input/internal/j6$b;

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v3, p0, v1}, Landroidx/compose/foundation/text/input/internal/j6$b;-><init>(Landroidx/compose/foundation/text/input/internal/j6;Lkotlin/coroutines/Continuation;)V

    .line 11
    const/4 v4, 0x3

    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 17
    const/4 p0, 0x1

    .line 18
    return p0
.end method

.method private static final ed(Landroidx/compose/foundation/text/input/internal/j6;)Z
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 4
    move-result-object v0

    .line 5
    new-instance v3, Landroidx/compose/foundation/text/input/internal/j6$c;

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v3, p0, v1}, Landroidx/compose/foundation/text/input/internal/j6$c;-><init>(Landroidx/compose/foundation/text/input/internal/j6;Lkotlin/coroutines/Continuation;)V

    .line 11
    const/4 v4, 0x3

    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 17
    const/4 p0, 0x1

    .line 18
    return p0
.end method

.method private static final fd(Landroidx/compose/foundation/text/input/internal/j6;Ljava/util/List;)Z
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/j6;->t:Landroidx/compose/foundation/text/input/internal/d7;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/d7;->f()Landroidx/compose/ui/text/m4;

    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 9
    invoke-interface {p1, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method private static final gd(ZLandroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/ui/text/f;)Z
    .locals 0

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    iget-object p0, p1, Landroidx/compose/foundation/text/input/internal/j6;->s:Landroidx/compose/foundation/text/input/internal/n7;

    .line 7
    invoke-virtual {p0, p2}, Landroidx/compose/foundation/text/input/internal/n7;->I(Ljava/lang/CharSequence;)V

    .line 10
    const/4 p0, 0x1

    .line 11
    return p0
.end method

.method private static final hd(ZLandroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/ui/text/f;)Z
    .locals 7

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    iget-object v0, p1, Landroidx/compose/foundation/text/input/internal/j6;->s:Landroidx/compose/foundation/text/input/internal/n7;

    .line 7
    const/16 v5, 0xc

    .line 9
    const/4 v6, 0x0

    .line 10
    const/4 v2, 0x1

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    move-object v1, p2

    .line 14
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/text/input/internal/n7;->K(Landroidx/compose/foundation/text/input/internal/n7;Ljava/lang/CharSequence;ZLandroidx/compose/foundation/text/input/internal/undo/c;ZILjava/lang/Object;)V

    .line 17
    const/4 p0, 0x1

    .line 18
    return p0
.end method

.method private static final id(Landroidx/compose/foundation/text/input/internal/j6;IIZ)Z
    .locals 6

    .prologue
    .line 1
    if-eqz p3, :cond_0

    .line 3
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->s:Landroidx/compose/foundation/text/input/internal/n7;

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->u()Landroidx/compose/foundation/text/input/m;

    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->s:Landroidx/compose/foundation/text/input/internal/n7;

    .line 12
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 15
    move-result-object v0

    .line 16
    :goto_0
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 19
    move-result-wide v1

    .line 20
    iget-boolean v3, p0, Landroidx/compose/foundation/text/input/internal/j6;->w:Z

    .line 22
    if-eqz v3, :cond_6

    .line 24
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 27
    move-result v3

    .line 28
    if-ltz v3, :cond_6

    .line 30
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    .line 33
    move-result v3

    .line 34
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->length()I

    .line 37
    move-result v0

    .line 38
    if-le v3, v0, :cond_1

    .line 40
    goto :goto_4

    .line 41
    :cond_1
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->n(J)I

    .line 44
    move-result v0

    .line 45
    const/4 v3, 0x1

    .line 46
    if-ne p1, v0, :cond_2

    .line 48
    const-wide v4, 0xffffffffL

    .line 53
    and-long v0, v1, v4

    .line 55
    long-to-int v0, v0

    .line 56
    if-ne p2, v0, :cond_2

    .line 58
    return v3

    .line 59
    :cond_2
    invoke-static {p1, p2}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 62
    move-result-wide v0

    .line 63
    if-nez p3, :cond_4

    .line 65
    if-ne p1, p2, :cond_3

    .line 67
    goto :goto_1

    .line 68
    :cond_3
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->u:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 70
    sget-object p2, Landroidx/compose/foundation/text/input/internal/selection/r0;->Selection:Landroidx/compose/foundation/text/input/internal/selection/r0;

    .line 72
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/a0;->x1(Landroidx/compose/foundation/text/input/internal/selection/r0;)V

    .line 75
    goto :goto_2

    .line 76
    :cond_4
    :goto_1
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->u:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 78
    sget-object p2, Landroidx/compose/foundation/text/input/internal/selection/r0;->None:Landroidx/compose/foundation/text/input/internal/selection/r0;

    .line 80
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/a0;->x1(Landroidx/compose/foundation/text/input/internal/selection/r0;)V

    .line 83
    :goto_2
    if-eqz p3, :cond_5

    .line 85
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/j6;->s:Landroidx/compose/foundation/text/input/internal/n7;

    .line 87
    invoke-virtual {p0, v0, v1}, Landroidx/compose/foundation/text/input/internal/n7;->P(J)V

    .line 90
    goto :goto_3

    .line 91
    :cond_5
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/j6;->s:Landroidx/compose/foundation/text/input/internal/n7;

    .line 93
    invoke-virtual {p0, v0, v1}, Landroidx/compose/foundation/text/input/internal/n7;->O(J)V

    .line 96
    :goto_3
    return v3

    .line 97
    :cond_6
    :goto_4
    const/4 p0, 0x0

    .line 98
    return p0
.end method

.method private static final jd(Landroidx/compose/foundation/text/input/internal/j6;I)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/j6;->Pd(I)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method private final je(Z)V
    .locals 6

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->y:Landroidx/compose/foundation/text/m5;

    .line 5
    invoke-virtual {p1}, Landroidx/compose/foundation/text/m5;->B()Z

    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    invoke-static {p0}, Landroidx/compose/foundation/content/internal/f;->d(Landroidx/compose/ui/modifier/j;)Landroidx/compose/foundation/content/internal/c;

    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 19
    move-result-object v0

    .line 20
    new-instance v3, Landroidx/compose/foundation/text/input/internal/j6$j;

    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-direct {v3, p0, p1, v1}, Landroidx/compose/foundation/text/input/internal/j6$j;-><init>(Landroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/foundation/content/internal/c;Lkotlin/coroutines/Continuation;)V

    .line 26
    const/4 v4, 0x3

    .line 27
    const/4 v5, 0x0

    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->Y:Lkotlinx/coroutines/m2;

    .line 35
    return-void
.end method

.method private static final kd(Landroidx/compose/foundation/text/input/internal/j6;)Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/j6;->Ld()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/j6;->Ud()V

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->x:Z

    .line 13
    if-nez v0, :cond_1

    .line 15
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/j6;->Vd()Landroidx/compose/ui/platform/v4;

    .line 18
    move-result-object p0

    .line 19
    invoke-interface {p0}, Landroidx/compose/ui/platform/v4;->a()V

    .line 22
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 23
    return p0
.end method

.method private static final ld(Landroidx/compose/foundation/text/input/internal/j6;)Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/j6;->Ld()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/j6;->Ud()V

    .line 10
    :cond_0
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/j6;->u:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 12
    sget-object v0, Landroidx/compose/foundation/text/input/internal/selection/r0;->Selection:Landroidx/compose/foundation/text/input/internal/selection/r0;

    .line 14
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->x1(Landroidx/compose/foundation/text/input/internal/selection/r0;)V

    .line 17
    const/4 p0, 0x1

    .line 18
    return p0
.end method

.method private static final le(Landroidx/compose/foundation/text/input/internal/j6;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->t(Landroidx/compose/ui/node/j;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final md(Landroidx/compose/foundation/text/input/internal/j6;)Z
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 4
    move-result-object v0

    .line 5
    new-instance v3, Landroidx/compose/foundation/text/input/internal/j6$a;

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v3, p0, v1}, Landroidx/compose/foundation/text/input/internal/j6$a;-><init>(Landroidx/compose/foundation/text/input/internal/j6;Lkotlin/coroutines/Continuation;)V

    .line 11
    const/4 v4, 0x3

    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 17
    const/4 p0, 0x1

    .line 18
    return p0
.end method

.method private final me()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/l5;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/input/internal/l5;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 6
    invoke-static {p0, v0}, Landroidx/compose/ui/node/t1;->a(Landroidx/compose/ui/g0$d;Lkotlin/jvm/functions/Function0;)V

    .line 9
    return-void
.end method

.method private static final nd(Landroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/foundation/text/b5;)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 4
    move-result-object v0

    .line 5
    sget-object v2, Lkotlinx/coroutines/t0;->UNDISPATCHED:Lkotlinx/coroutines/t0;

    .line 7
    new-instance v3, Landroidx/compose/foundation/text/input/internal/j6$e;

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v3, p1, p0, v1}, Landroidx/compose/foundation/text/input/internal/j6$e;-><init>(Landroidx/compose/foundation/text/b5;Landroidx/compose/foundation/text/input/internal/j6;Lkotlin/coroutines/Continuation;)V

    .line 13
    const/4 v4, 0x1

    .line 14
    const/4 v5, 0x0

    .line 15
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    return-object p0
.end method

.method private static final ne(Landroidx/compose/foundation/text/input/internal/j6;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/ui/platform/o1;->H()Landroidx/compose/runtime/g6;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, v0}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroidx/compose/ui/platform/s5;

    .line 11
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->I:Landroidx/compose/ui/platform/s5;

    .line 13
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/j6;->Rd()V

    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p0
.end method

.method private final od(I)Z
    .locals 3

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/input/t;->b:Landroidx/compose/ui/text/input/t$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/text/input/t;->d()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne p1, v1, :cond_0

    .line 13
    invoke-static {}, Landroidx/compose/ui/platform/o1;->n()Landroidx/compose/runtime/g6;

    .line 16
    move-result-object p1

    .line 17
    invoke-static {p0, p1}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Landroidx/compose/ui/focus/s;

    .line 23
    sget-object v0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 25
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-static {}, Landroidx/compose/ui/focus/h;->e()I

    .line 31
    move-result v0

    .line 32
    invoke-interface {p1, v0}, Landroidx/compose/ui/focus/s;->c(I)Z

    .line 35
    return v2

    .line 36
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    invoke-static {}, Landroidx/compose/ui/text/input/t;->f()I

    .line 42
    move-result v1

    .line 43
    if-ne p1, v1, :cond_1

    .line 45
    invoke-static {}, Landroidx/compose/ui/platform/o1;->n()Landroidx/compose/runtime/g6;

    .line 48
    move-result-object p1

    .line 49
    invoke-static {p0, p1}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 52
    move-result-object p1

    .line 53
    check-cast p1, Landroidx/compose/ui/focus/s;

    .line 55
    sget-object v0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 57
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    invoke-static {}, Landroidx/compose/ui/focus/h;->f()I

    .line 63
    move-result v0

    .line 64
    invoke-interface {p1, v0}, Landroidx/compose/ui/focus/s;->c(I)Z

    .line 67
    return v2

    .line 68
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    invoke-static {}, Landroidx/compose/ui/text/input/t;->b()I

    .line 74
    move-result v0

    .line 75
    if-ne p1, v0, :cond_2

    .line 77
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/j6;->Vd()Landroidx/compose/ui/platform/v4;

    .line 80
    move-result-object p1

    .line 81
    invoke-interface {p1}, Landroidx/compose/ui/platform/v4;->c()V

    .line 84
    return v2

    .line 85
    :cond_2
    const/4 p1, 0x0

    .line 86
    return p1
.end method

.method private final pd()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->Y:Lkotlinx/coroutines/m2;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    const/4 v2, 0x1

    .line 7
    invoke-static {v0, v1, v2, v1}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 10
    :cond_0
    iput-object v1, p0, Landroidx/compose/foundation/text/input/internal/j6;->Y:Lkotlinx/coroutines/m2;

    .line 12
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->D:Lkotlinx/coroutines/flow/h0;

    .line 14
    if-eqz v0, :cond_1

    .line 16
    invoke-interface {v0}, Lkotlinx/coroutines/flow/h0;->d()V

    .line 19
    :cond_1
    return-void
.end method

.method private static final qd(Landroidx/compose/foundation/text/input/internal/j6;)Ljava/util/Set;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/content/internal/f;->d(Landroidx/compose/ui/modifier/j;)Landroidx/compose/foundation/content/internal/c;

    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    invoke-static {}, Landroidx/compose/foundation/text/input/internal/h5;->a()Ljava/util/Set;

    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-static {}, Landroidx/compose/foundation/text/input/internal/h5;->b()Ljava/util/Set;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static synthetic rc(Landroidx/compose/foundation/text/input/internal/j6;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/j6;->ne(Landroidx/compose/foundation/text/input/internal/j6;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final rd(Landroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/ui/platform/f1;Landroidx/compose/ui/platform/g1;)Z
    .locals 9

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/j6;->xd()V

    .line 4
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->u:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 6
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->H()V

    .line 9
    invoke-static {p1}, Lv/i;->c(Landroidx/compose/ui/platform/f1;)Ljava/lang/String;

    .line 12
    move-result-object v0

    .line 13
    invoke-static {p0}, Landroidx/compose/foundation/content/internal/f;->d(Landroidx/compose/ui/modifier/j;)Landroidx/compose/foundation/content/internal/c;

    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_1

    .line 19
    new-instance v2, Lv/h;

    .line 21
    sget-object v0, Lv/h$a;->b:Lv/h$a$a;

    .line 23
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {}, Lv/h$a;->b()I

    .line 29
    move-result v5

    .line 30
    const/4 v8, 0x0

    .line 31
    const/4 v6, 0x0

    .line 32
    const/16 v7, 0x8

    .line 34
    move-object v3, p1

    .line 35
    move-object v4, p2

    .line 36
    invoke-direct/range {v2 .. v8}, Lv/h;-><init>(Landroidx/compose/ui/platform/f1;Landroidx/compose/ui/platform/g1;ILv/b;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 39
    invoke-virtual {v1}, Landroidx/compose/foundation/content/internal/c;->a()Lv/e;

    .line 42
    move-result-object p1

    .line 43
    invoke-interface {p1, v2}, Lv/e;->c(Lv/h;)Lv/h;

    .line 46
    move-result-object p1

    .line 47
    if-eqz p1, :cond_0

    .line 49
    invoke-virtual {p1}, Lv/h;->a()Landroidx/compose/ui/platform/f1;

    .line 52
    move-result-object p1

    .line 53
    if-eqz p1, :cond_0

    .line 55
    invoke-static {p1}, Lv/i;->c(Landroidx/compose/ui/platform/f1;)Ljava/lang/String;

    .line 58
    move-result-object p1

    .line 59
    :goto_0
    move-object v0, p1

    .line 60
    goto :goto_1

    .line 61
    :cond_0
    const/4 p1, 0x0

    .line 62
    goto :goto_0

    .line 63
    :cond_1
    :goto_1
    move-object v2, v0

    .line 64
    if-eqz v2, :cond_2

    .line 66
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/j6;->s:Landroidx/compose/foundation/text/input/internal/n7;

    .line 68
    const/4 v4, 0x0

    .line 69
    const/4 v5, 0x0

    .line 70
    const/4 v3, 0x0

    .line 71
    const/16 v6, 0xe

    .line 73
    const/4 v7, 0x0

    .line 74
    invoke-static/range {v1 .. v7}, Landroidx/compose/foundation/text/input/internal/n7;->K(Landroidx/compose/foundation/text/input/internal/n7;Ljava/lang/CharSequence;ZLandroidx/compose/foundation/text/input/internal/undo/c;ZILjava/lang/Object;)V

    .line 77
    :cond_2
    const/4 p0, 0x1

    .line 78
    return p0
.end method

.method public static synthetic sc(Landroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/ui/platform/f1;Landroidx/compose/ui/platform/g1;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/j6;->rd(Landroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/ui/platform/f1;Landroidx/compose/ui/platform/g1;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method private static final sd(Landroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/ui/draganddrop/c;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/content/internal/f;->d(Landroidx/compose/ui/modifier/j;)Landroidx/compose/foundation/content/internal/c;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {p0, p1}, Landroidx/compose/foundation/content/internal/a;->b(Landroidx/compose/ui/node/j;Landroidx/compose/ui/draganddrop/c;)V

    .line 10
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method public static synthetic tc(ZLandroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/ui/text/f;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/j6;->hd(ZLandroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/ui/text/f;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final td(Landroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/ui/draganddrop/c;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    new-instance p1, Landroidx/compose/foundation/text/input/internal/j1$a;

    .line 3
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 6
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->B:Landroidx/compose/foundation/interaction/j;

    .line 8
    invoke-interface {v0, p1}, Landroidx/compose/foundation/interaction/j;->a(Landroidx/compose/foundation/interaction/g;)Z

    .line 11
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->G:Landroidx/compose/foundation/text/input/internal/j1$a;

    .line 13
    invoke-static {p0}, Landroidx/compose/foundation/content/internal/f;->d(Landroidx/compose/ui/modifier/j;)Landroidx/compose/foundation/content/internal/c;

    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_0

    .line 19
    invoke-virtual {p0}, Landroidx/compose/foundation/content/internal/c;->a()Lv/e;

    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_0

    .line 25
    invoke-interface {p0}, Lv/e;->a()V

    .line 28
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    return-object p0
.end method

.method public static uc(Landroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/ui/draganddrop/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/j6;->xd()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final ud(Landroidx/compose/foundation/text/input/internal/j6;Lo0/g;)Lkotlin/Unit;
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->t:Landroidx/compose/foundation/text/input/internal/d7;

    .line 3
    invoke-virtual {p1}, Lo0/g;->B()J

    .line 6
    move-result-wide v1

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/text/input/internal/e7;->e(Landroidx/compose/foundation/text/input/internal/d7;J)J

    .line 10
    move-result-wide v4

    .line 11
    iget-object v3, p0, Landroidx/compose/foundation/text/input/internal/j6;->t:Landroidx/compose/foundation/text/input/internal/d7;

    .line 13
    const/4 v7, 0x2

    .line 14
    const/4 v8, 0x0

    .line 15
    const/4 v6, 0x0

    .line 16
    invoke-static/range {v3 .. v8}, Landroidx/compose/foundation/text/input/internal/d7;->i(Landroidx/compose/foundation/text/input/internal/d7;JZILjava/lang/Object;)I

    .line 19
    move-result p1

    .line 20
    if-ltz p1, :cond_0

    .line 22
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->s:Landroidx/compose/foundation/text/input/internal/n7;

    .line 24
    invoke-static {p1, p1}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 27
    move-result-wide v1

    .line 28
    invoke-virtual {v0, v1, v2}, Landroidx/compose/foundation/text/input/internal/n7;->O(J)V

    .line 31
    :cond_0
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/j6;->u:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 33
    sget-object p1, Landroidx/compose/foundation/text/m4;->Cursor:Landroidx/compose/foundation/text/m4;

    .line 35
    invoke-virtual {p0, p1, v4, v5}, Landroidx/compose/foundation/text/input/internal/selection/a0;->u1(Landroidx/compose/foundation/text/m4;J)V

    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    return-object p0
.end method

.method public static synthetic vc(Landroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/ui/draganddrop/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/internal/j6;->td(Landroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/ui/draganddrop/c;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final vd(Landroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/ui/draganddrop/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/j6;->xd()V

    .line 4
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->u:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 6
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->H()V

    .line 9
    invoke-static {p0}, Landroidx/compose/foundation/content/internal/f;->d(Landroidx/compose/ui/modifier/j;)Landroidx/compose/foundation/content/internal/c;

    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_0

    .line 15
    invoke-virtual {p0}, Landroidx/compose/foundation/content/internal/c;->a()Lv/e;

    .line 18
    move-result-object p0

    .line 19
    if-eqz p0, :cond_0

    .line 21
    invoke-interface {p0}, Lv/e;->e()V

    .line 24
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    return-object p0
.end method

.method public static synthetic wc(Landroidx/compose/foundation/text/input/internal/j6;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/j6;->Sd(Landroidx/compose/foundation/text/input/internal/j6;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final wd(Landroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/ui/draganddrop/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/j6;->xd()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic xc(Landroidx/compose/foundation/text/input/internal/j6;Lo0/g;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/internal/j6;->ud(Landroidx/compose/foundation/text/input/internal/j6;Lo0/g;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final xd()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->G:Landroidx/compose/foundation/text/input/internal/j1$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/j6;->B:Landroidx/compose/foundation/interaction/j;

    .line 7
    new-instance v2, Landroidx/compose/foundation/text/input/internal/j1$b;

    .line 9
    invoke-direct {v2, v0}, Landroidx/compose/foundation/text/input/internal/j1$b;-><init>(Landroidx/compose/foundation/text/input/internal/j1$a;)V

    .line 12
    invoke-interface {v1, v2}, Landroidx/compose/foundation/interaction/j;->a(Landroidx/compose/foundation/interaction/g;)Z

    .line 15
    const/4 v0, 0x0

    .line 16
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->G:Landroidx/compose/foundation/text/input/internal/j1$a;

    .line 18
    :cond_0
    return-void
.end method

.method public static synthetic yc(Landroidx/compose/foundation/text/input/internal/j6;IIZ)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/text/input/internal/j6;->id(Landroidx/compose/foundation/text/input/internal/j6;IIZ)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final yd(Landroidx/compose/foundation/text/input/internal/j6;Z)Lkotlin/Unit;
    .locals 5

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->w:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->x:Z

    .line 9
    if-nez v0, :cond_0

    .line 11
    move v0, v2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, v1

    .line 14
    :goto_0
    if-eqz p1, :cond_1

    .line 16
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/j6;->bd()V

    .line 19
    if-eqz v0, :cond_2

    .line 21
    invoke-direct {p0, v1}, Landroidx/compose/foundation/text/input/internal/j6;->je(Z)V

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/j6;->pd()V

    .line 28
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->s:Landroidx/compose/foundation/text/input/internal/n7;

    .line 30
    invoke-static {p1}, Landroidx/compose/foundation/text/input/internal/n7;->f(Landroidx/compose/foundation/text/input/internal/n7;)Landroidx/compose/foundation/text/input/q;

    .line 33
    move-result-object v0

    .line 34
    invoke-static {p1}, Landroidx/compose/foundation/text/input/internal/n7;->e(Landroidx/compose/foundation/text/input/internal/n7;)Landroidx/compose/foundation/text/input/c;

    .line 37
    move-result-object v1

    .line 38
    sget-object v3, Landroidx/compose/foundation/text/input/internal/undo/c;->MergeIfPossible:Landroidx/compose/foundation/text/input/internal/undo/c;

    .line 40
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {v4}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 47
    move-result-object v4

    .line 48
    invoke-virtual {v4}, Landroidx/compose/foundation/text/input/internal/p;->e()V

    .line 51
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 54
    move-result-object v4

    .line 55
    invoke-virtual {v4}, Landroidx/compose/foundation/text/input/k;->i()V

    .line 58
    invoke-static {p1, v4}, Landroidx/compose/foundation/text/input/internal/n7;->g(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/k;)V

    .line 61
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/foundation/text/input/q;->a(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/c;ZLandroidx/compose/foundation/text/input/internal/undo/c;)V

    .line 64
    invoke-static {v0, v2}, Landroidx/compose/foundation/text/input/q;->b(Landroidx/compose/foundation/text/input/q;Z)V

    .line 67
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->s:Landroidx/compose/foundation/text/input/internal/n7;

    .line 69
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/n7;->l()V

    .line 72
    :cond_2
    :goto_1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/j6;->me()V

    .line 75
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    return-object p0
.end method

.method public static synthetic zc(Landroidx/compose/foundation/text/input/internal/j6;)Ljava/util/Set;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/j6;->qd(Landroidx/compose/foundation/text/input/internal/j6;)Ljava/util/Set;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final zd()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->p0:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result v0

    .line 13
    return v0
.end method


# virtual methods
.method public final Ad()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->w:Z

    .line 3
    return v0
.end method

.method public final Bd()Landroidx/compose/foundation/text/input/c;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->v:Landroidx/compose/foundation/text/input/c;

    .line 3
    return-object v0
.end method

.method public final Cd()Landroidx/compose/foundation/interaction/j;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->B:Landroidx/compose/foundation/interaction/j;

    .line 3
    return-object v0
.end method

.method public final Dd()Landroidx/compose/foundation/text/input/f;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->z:Landroidx/compose/foundation/text/input/f;

    .line 3
    return-object v0
.end method

.method public final Ed()Landroidx/compose/foundation/text/m5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->y:Landroidx/compose/foundation/text/m5;

    .line 3
    return-object v0
.end method

.method public final Fd()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->x:Z

    .line 3
    return v0
.end method

.method public G(Landroidx/compose/ui/layout/j0;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->H:Landroidx/compose/ui/draganddrop/k;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/node/f0;->G(Landroidx/compose/ui/layout/j0;)V

    .line 6
    return-void
.end method

.method public G9(Landroid/view/KeyEvent;)Z
    .locals 10
    .param p1    # Landroid/view/KeyEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->M:Landroidx/compose/foundation/text/input/internal/s6;

    .line 3
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/j6;->s:Landroidx/compose/foundation/text/input/internal/n7;

    .line 5
    iget-object v3, p0, Landroidx/compose/foundation/text/input/internal/j6;->t:Landroidx/compose/foundation/text/input/internal/d7;

    .line 7
    iget-object v4, p0, Landroidx/compose/foundation/text/input/internal/j6;->u:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 9
    iget-object v5, p0, Landroidx/compose/foundation/text/input/internal/j6;->X:Lkotlin/jvm/functions/Function1;

    .line 11
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/j6;->Vd()Landroidx/compose/ui/platform/v4;

    .line 14
    move-result-object v6

    .line 15
    iget-boolean v1, p0, Landroidx/compose/foundation/text/input/internal/j6;->w:Z

    .line 17
    if-eqz v1, :cond_0

    .line 19
    iget-boolean v1, p0, Landroidx/compose/foundation/text/input/internal/j6;->x:Z

    .line 21
    if-nez v1, :cond_0

    .line 23
    const/4 v1, 0x1

    .line 24
    :goto_0
    move v7, v1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    const/4 v1, 0x0

    .line 27
    goto :goto_0

    .line 28
    :goto_1
    iget-boolean v8, p0, Landroidx/compose/foundation/text/input/internal/j6;->A:Z

    .line 30
    new-instance v9, Landroidx/compose/foundation/text/input/internal/z5;

    .line 32
    invoke-direct {v9, p0}, Landroidx/compose/foundation/text/input/internal/z5;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 35
    move-object v1, p1

    .line 36
    invoke-virtual/range {v0 .. v9}, Landroidx/compose/foundation/text/input/internal/s6;->d(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/platform/v4;ZZLkotlin/jvm/functions/Function0;)Z

    .line 39
    move-result p1

    .line 40
    return p1
.end method

.method public final Gd()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->A:Z

    .line 3
    return v0
.end method

.method public final Hd()Lkotlinx/coroutines/flow/h0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/h0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->D:Lkotlinx/coroutines/flow/h0;

    .line 3
    return-object v0
.end method

.method public final Id()Landroidx/compose/foundation/text/input/internal/selection/a0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->u:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 3
    return-object v0
.end method

.method public final Jd()Landroidx/compose/foundation/text/input/internal/n7;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->s:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    return-object v0
.end method

.method public final Kd()Landroidx/compose/foundation/text/input/internal/d7;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->t:Landroidx/compose/foundation/text/input/internal/d7;

    .line 3
    return-object v0
.end method

.method public final Md()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->C:Z

    .line 3
    return v0
.end method

.method public Pb()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/j6;->me()V

    .line 4
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->u:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 6
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/j6;->Z:Lkotlin/jvm/functions/Function0;

    .line 8
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->j1(Lkotlin/jvm/functions/Function0;)V

    .line 11
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->w:Z

    .line 13
    if-eqz v0, :cond_0

    .line 15
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->E:Landroidx/compose/foundation/e3;

    .line 17
    invoke-virtual {p0, v0}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 20
    :cond_0
    return-void
.end method

.method public Qb()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/j6;->pd()V

    .line 4
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->u:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->j1(Lkotlin/jvm/functions/Function0;)V

    .line 10
    return-void
.end method

.method public S(Landroidx/compose/ui/graphics/drawscope/c;)V
    .locals 18
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 6
    invoke-direct {v0}, Landroidx/compose/foundation/text/input/internal/j6;->zd()Z

    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 12
    invoke-static {}, Landroidx/compose/foundation/text/m;->c()Landroidx/compose/runtime/g6;

    .line 15
    move-result-object v1

    .line 16
    invoke-static {v0, v1}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Landroidx/compose/ui/graphics/x1;

    .line 22
    invoke-static {}, Landroidx/compose/foundation/text/m;->d()Landroidx/compose/runtime/g6;

    .line 25
    move-result-object v2

    .line 26
    invoke-static {v0, v2}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Landroidx/compose/ui/graphics/h2;

    .line 32
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 35
    move-result-wide v2

    .line 36
    const v4, 0x4dffeb3b    # 5.3670077E8f

    .line 39
    invoke-static {v4}, Landroidx/compose/ui/graphics/j2;->b(I)J

    .line 42
    move-result-wide v4

    .line 43
    invoke-static {v1, v2, v3, v4, v5}, Landroidx/compose/foundation/text/m;->f(Landroidx/compose/ui/graphics/x1;JJ)Landroidx/compose/ui/graphics/x1;

    .line 46
    move-result-object v7

    .line 47
    const/16 v16, 0x7e

    .line 49
    const/16 v17, 0x0

    .line 51
    const-wide/16 v8, 0x0

    .line 53
    const-wide/16 v10, 0x0

    .line 55
    const/4 v12, 0x0

    .line 56
    const/4 v13, 0x0

    .line 57
    const/4 v14, 0x0

    .line 58
    const/4 v15, 0x0

    .line 59
    move-object/from16 v6, p1

    .line 61
    invoke-static/range {v6 .. v17}, Landroidx/compose/ui/graphics/drawscope/f;->d4(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/x1;JJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 64
    :cond_0
    return-void
.end method

.method public W5()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public X7()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/j6;->me()V

    .line 4
    return-void
.end method

.method public final Xd(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->w:Z

    .line 3
    return-void
.end method

.method public final Yd(Landroidx/compose/foundation/text/input/c;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/input/c;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->v:Landroidx/compose/foundation/text/input/c;

    .line 3
    return-void
.end method

.method public final Zd(Landroidx/compose/foundation/interaction/j;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->B:Landroidx/compose/foundation/interaction/j;

    .line 3
    return-void
.end method

.method public final ae(Landroidx/compose/foundation/text/input/f;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/input/f;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->z:Landroidx/compose/foundation/text/input/f;

    .line 3
    return-void
.end method

.method public final be(Landroidx/compose/foundation/text/m5;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/m5;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->y:Landroidx/compose/foundation/text/m5;

    .line 3
    return-void
.end method

.method public final ce(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->C:Z

    .line 3
    return-void
.end method

.method public final de(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->x:Z

    .line 3
    return-void
.end method

.method public final ee(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->A:Z

    .line 3
    return-void
.end method

.method public f7(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V
    .locals 1
    .param p1    # Landroidx/compose/ui/input/pointer/s;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/input/pointer/u;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->F:Landroidx/compose/ui/input/pointer/c1;

    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/compose/ui/node/f2;->f7(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V

    .line 6
    return-void
.end method

.method public final fe(Lkotlinx/coroutines/flow/h0;)V
    .locals 0
    .param p1    # Lkotlinx/coroutines/flow/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/flow/h0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->D:Lkotlinx/coroutines/flow/h0;

    .line 3
    return-void
.end method

.method public final ge(Landroidx/compose/foundation/text/input/internal/selection/a0;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/input/internal/selection/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->u:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 3
    return-void
.end method

.method public final he(Landroidx/compose/foundation/text/input/internal/n7;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/input/internal/n7;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->s:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    return-void
.end method

.method public final ie(Landroidx/compose/foundation/text/input/internal/d7;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/input/internal/d7;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->t:Landroidx/compose/foundation/text/input/internal/d7;

    .line 3
    return-void
.end method

.method public final ke(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/c;ZZLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;ZLandroidx/compose/foundation/interaction/j;ZLkotlinx/coroutines/flow/h0;)V
    .locals 19
    .param p1    # Landroidx/compose/foundation/text/input/internal/n7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/text/input/internal/d7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/text/input/internal/selection/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/text/input/c;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/text/m5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/text/input/f;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p12    # Lkotlinx/coroutines/flow/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/internal/n7;",
            "Landroidx/compose/foundation/text/input/internal/d7;",
            "Landroidx/compose/foundation/text/input/internal/selection/a0;",
            "Landroidx/compose/foundation/text/input/c;",
            "ZZ",
            "Landroidx/compose/foundation/text/m5;",
            "Landroidx/compose/foundation/text/input/f;",
            "Z",
            "Landroidx/compose/foundation/interaction/j;",
            "Z",
            "Lkotlinx/coroutines/flow/h0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v2, p3

    .line 7
    move/from16 v3, p5

    .line 9
    move/from16 v4, p6

    .line 11
    move-object/from16 v5, p7

    .line 13
    move-object/from16 v6, p10

    .line 15
    move/from16 v7, p11

    .line 17
    move-object/from16 v8, p12

    .line 19
    iget-boolean v9, v0, Landroidx/compose/foundation/text/input/internal/j6;->w:Z

    .line 21
    if-eqz v9, :cond_0

    .line 23
    iget-boolean v12, v0, Landroidx/compose/foundation/text/input/internal/j6;->x:Z

    .line 25
    if-nez v12, :cond_0

    .line 27
    const/4 v12, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v12, 0x0

    .line 30
    :goto_0
    iget-object v13, v0, Landroidx/compose/foundation/text/input/internal/j6;->s:Landroidx/compose/foundation/text/input/internal/n7;

    .line 32
    iget-object v14, v0, Landroidx/compose/foundation/text/input/internal/j6;->y:Landroidx/compose/foundation/text/m5;

    .line 34
    iget-object v15, v0, Landroidx/compose/foundation/text/input/internal/j6;->u:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 36
    iget-object v11, v0, Landroidx/compose/foundation/text/input/internal/j6;->B:Landroidx/compose/foundation/interaction/j;

    .line 38
    iget-boolean v10, v0, Landroidx/compose/foundation/text/input/internal/j6;->C:Z

    .line 40
    move-object/from16 v16, v11

    .line 42
    iget-object v11, v0, Landroidx/compose/foundation/text/input/internal/j6;->D:Lkotlinx/coroutines/flow/h0;

    .line 44
    if-eqz v3, :cond_1

    .line 46
    if-nez v4, :cond_1

    .line 48
    move-object/from16 v17, v15

    .line 50
    const/4 v15, 0x1

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    move-object/from16 v17, v15

    .line 54
    const/4 v15, 0x0

    .line 55
    :goto_1
    iput-object v1, v0, Landroidx/compose/foundation/text/input/internal/j6;->s:Landroidx/compose/foundation/text/input/internal/n7;

    .line 57
    move/from16 v18, v10

    .line 59
    move-object/from16 v10, p2

    .line 61
    iput-object v10, v0, Landroidx/compose/foundation/text/input/internal/j6;->t:Landroidx/compose/foundation/text/input/internal/d7;

    .line 63
    iput-object v2, v0, Landroidx/compose/foundation/text/input/internal/j6;->u:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 65
    move-object/from16 v10, p4

    .line 67
    iput-object v10, v0, Landroidx/compose/foundation/text/input/internal/j6;->v:Landroidx/compose/foundation/text/input/c;

    .line 69
    iput-boolean v3, v0, Landroidx/compose/foundation/text/input/internal/j6;->w:Z

    .line 71
    iput-boolean v4, v0, Landroidx/compose/foundation/text/input/internal/j6;->x:Z

    .line 73
    iput-object v5, v0, Landroidx/compose/foundation/text/input/internal/j6;->y:Landroidx/compose/foundation/text/m5;

    .line 75
    move-object/from16 v4, p8

    .line 77
    iput-object v4, v0, Landroidx/compose/foundation/text/input/internal/j6;->z:Landroidx/compose/foundation/text/input/f;

    .line 79
    move/from16 v4, p9

    .line 81
    iput-boolean v4, v0, Landroidx/compose/foundation/text/input/internal/j6;->A:Z

    .line 83
    iput-object v6, v0, Landroidx/compose/foundation/text/input/internal/j6;->B:Landroidx/compose/foundation/interaction/j;

    .line 85
    iput-boolean v7, v0, Landroidx/compose/foundation/text/input/internal/j6;->C:Z

    .line 87
    iput-object v8, v0, Landroidx/compose/foundation/text/input/internal/j6;->D:Lkotlinx/coroutines/flow/h0;

    .line 89
    if-ne v15, v12, :cond_2

    .line 91
    invoke-static {v1, v13}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 94
    move-result v1

    .line 95
    if-eqz v1, :cond_2

    .line 97
    invoke-static {v5, v14}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 100
    move-result v1

    .line 101
    if-eqz v1, :cond_2

    .line 103
    invoke-static {v8, v11}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 106
    move-result v1

    .line 107
    if-nez v1, :cond_5

    .line 109
    :cond_2
    if-eqz v15, :cond_4

    .line 111
    invoke-direct {v0}, Landroidx/compose/foundation/text/input/internal/j6;->Ld()Z

    .line 114
    move-result v1

    .line 115
    if-nez v1, :cond_3

    .line 117
    iget-object v1, v0, Landroidx/compose/foundation/text/input/internal/j6;->Y:Lkotlinx/coroutines/m2;

    .line 119
    if-eqz v1, :cond_4

    .line 121
    :cond_3
    const/4 v1, 0x0

    .line 122
    invoke-direct {v0, v1}, Landroidx/compose/foundation/text/input/internal/j6;->je(Z)V

    .line 125
    goto :goto_2

    .line 126
    :cond_4
    if-nez v15, :cond_5

    .line 128
    invoke-direct {v0}, Landroidx/compose/foundation/text/input/internal/j6;->pd()V

    .line 131
    :cond_5
    :goto_2
    if-ne v3, v9, :cond_7

    .line 133
    if-ne v15, v12, :cond_7

    .line 135
    invoke-virtual {v5}, Landroidx/compose/foundation/text/m5;->u()I

    .line 138
    move-result v1

    .line 139
    invoke-virtual {v14}, Landroidx/compose/foundation/text/m5;->u()I

    .line 142
    move-result v4

    .line 143
    if-ne v1, v4, :cond_7

    .line 145
    move/from16 v1, v18

    .line 147
    if-eq v7, v1, :cond_6

    .line 149
    goto :goto_4

    .line 150
    :cond_6
    :goto_3
    move-object/from16 v1, v17

    .line 152
    goto :goto_5

    .line 153
    :cond_7
    :goto_4
    invoke-static {v0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 156
    move-result-object v1

    .line 157
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->i1()V

    .line 160
    goto :goto_3

    .line 161
    :goto_5
    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 164
    move-result v1

    .line 165
    if-nez v1, :cond_a

    .line 167
    iget-object v1, v0, Landroidx/compose/foundation/text/input/internal/j6;->F:Landroidx/compose/ui/input/pointer/c1;

    .line 169
    invoke-interface {v1}, Landroidx/compose/ui/input/pointer/c1;->L8()V

    .line 172
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 175
    move-result v1

    .line 176
    if-eqz v1, :cond_9

    .line 178
    iget-object v1, v0, Landroidx/compose/foundation/text/input/internal/j6;->Z:Lkotlin/jvm/functions/Function0;

    .line 180
    invoke-virtual {v2, v1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->j1(Lkotlin/jvm/functions/Function0;)V

    .line 183
    invoke-direct {v0}, Landroidx/compose/foundation/text/input/internal/j6;->Ld()Z

    .line 186
    move-result v1

    .line 187
    if-eqz v1, :cond_9

    .line 189
    iget-object v1, v0, Landroidx/compose/foundation/text/input/internal/j6;->L:Lkotlinx/coroutines/m2;

    .line 191
    if-eqz v1, :cond_9

    .line 193
    const/4 v4, 0x0

    .line 194
    if-eqz v1, :cond_8

    .line 196
    const/4 v5, 0x1

    .line 197
    invoke-static {v1, v4, v5, v4}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 200
    :cond_8
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 203
    move-result-object v10

    .line 204
    new-instance v13, Landroidx/compose/foundation/text/input/internal/j6$k;

    .line 206
    invoke-direct {v13, v2, v4}, Landroidx/compose/foundation/text/input/internal/j6$k;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/coroutines/Continuation;)V

    .line 209
    const/4 v14, 0x3

    .line 210
    const/4 v15, 0x0

    .line 211
    const/4 v11, 0x0

    .line 212
    const/4 v12, 0x0

    .line 213
    invoke-static/range {v10 .. v15}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 216
    move-result-object v1

    .line 217
    iput-object v1, v0, Landroidx/compose/foundation/text/input/internal/j6;->L:Lkotlinx/coroutines/m2;

    .line 219
    :cond_9
    new-instance v1, Landroidx/compose/foundation/text/input/internal/m5;

    .line 221
    invoke-direct {v1, v0}, Landroidx/compose/foundation/text/input/internal/m5;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 224
    invoke-virtual {v2, v1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->k1(Lkotlin/jvm/functions/Function0;)V

    .line 227
    :cond_a
    move-object/from16 v1, v16

    .line 229
    invoke-static {v6, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 232
    move-result v1

    .line 233
    if-nez v1, :cond_b

    .line 235
    iget-object v1, v0, Landroidx/compose/foundation/text/input/internal/j6;->F:Landroidx/compose/ui/input/pointer/c1;

    .line 237
    invoke-interface {v1}, Landroidx/compose/ui/input/pointer/c1;->L8()V

    .line 240
    iget-object v1, v0, Landroidx/compose/foundation/text/input/internal/j6;->E:Landroidx/compose/foundation/e3;

    .line 242
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 245
    move-result v1

    .line 246
    if-eqz v1, :cond_b

    .line 248
    iget-object v1, v0, Landroidx/compose/foundation/text/input/internal/j6;->E:Landroidx/compose/foundation/e3;

    .line 250
    invoke-virtual {v1, v6}, Landroidx/compose/foundation/e3;->Dc(Landroidx/compose/foundation/interaction/j;)V

    .line 253
    :cond_b
    if-eq v3, v9, :cond_d

    .line 255
    if-eqz v3, :cond_c

    .line 257
    iget-object v1, v0, Landroidx/compose/foundation/text/input/internal/j6;->E:Landroidx/compose/foundation/e3;

    .line 259
    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 262
    iget-object v1, v0, Landroidx/compose/foundation/text/input/internal/j6;->E:Landroidx/compose/foundation/e3;

    .line 264
    invoke-virtual {v1, v6}, Landroidx/compose/foundation/e3;->Dc(Landroidx/compose/foundation/interaction/j;)V

    .line 267
    return-void

    .line 268
    :cond_c
    iget-object v1, v0, Landroidx/compose/foundation/text/input/internal/j6;->E:Landroidx/compose/foundation/e3;

    .line 270
    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/m;->nc(Landroidx/compose/ui/node/j;)V

    .line 273
    :cond_d
    return-void
.end method

.method public p3(Landroid/view/KeyEvent;)Z
    .locals 6
    .param p1    # Landroid/view/KeyEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->M:Landroidx/compose/foundation/text/input/internal/s6;

    .line 3
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/j6;->s:Landroidx/compose/foundation/text/input/internal/n7;

    .line 5
    iget-object v3, p0, Landroidx/compose/foundation/text/input/internal/j6;->u:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 7
    invoke-static {}, Landroidx/compose/ui/platform/o1;->n()Landroidx/compose/runtime/g6;

    .line 10
    move-result-object v1

    .line 11
    invoke-static {p0, v1}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 14
    move-result-object v1

    .line 15
    move-object v4, v1

    .line 16
    check-cast v4, Landroidx/compose/ui/focus/s;

    .line 18
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/j6;->Vd()Landroidx/compose/ui/platform/v4;

    .line 21
    move-result-object v5

    .line 22
    move-object v1, p1

    .line 23
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/foundation/text/input/internal/s6;->e(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/ui/focus/s;Landroidx/compose/ui/platform/v4;)Z

    .line 26
    move-result p1

    .line 27
    return p1
.end method

.method public s4()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->F:Landroidx/compose/ui/input/pointer/c1;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/node/f2;->s4()V

    .line 6
    return-void
.end method

.method public t0(Landroidx/compose/ui/layout/j0;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->t:Landroidx/compose/foundation/text/input/internal/d7;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/text/input/internal/d7;->p(Landroidx/compose/ui/layout/j0;)V

    .line 6
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->w:Z

    .line 8
    if-eqz v0, :cond_0

    .line 10
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->E:Landroidx/compose/foundation/e3;

    .line 12
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/e3;->t0(Landroidx/compose/ui/layout/j0;)V

    .line 15
    :cond_0
    return-void
.end method

.method public u9(Landroidx/compose/ui/focus/c0;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/focus/c0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->u:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->p0()Lo0/j;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p1, v0}, Landroidx/compose/ui/focus/c0;->O(Lo0/j;)V

    .line 10
    return-void
.end method

.method public w(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->H:Landroidx/compose/ui/draganddrop/k;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/node/f0;->w(J)V

    .line 6
    return-void
.end method

.method public w0(Landroidx/compose/ui/semantics/k0;)V
    .locals 12
    .param p1    # Landroidx/compose/ui/semantics/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->s:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->r()Landroidx/compose/foundation/text/input/m;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 10
    move-result-wide v1

    .line 11
    new-instance v3, Landroidx/compose/ui/text/f;

    .line 13
    iget-object v4, p0, Landroidx/compose/foundation/text/input/internal/j6;->s:Landroidx/compose/foundation/text/input/internal/n7;

    .line 15
    invoke-virtual {v4}, Landroidx/compose/foundation/text/input/internal/n7;->u()Landroidx/compose/foundation/text/input/m;

    .line 18
    move-result-object v4

    .line 19
    invoke-virtual {v4}, Landroidx/compose/foundation/text/input/m;->toString()Ljava/lang/String;

    .line 22
    move-result-object v4

    .line 23
    const/4 v5, 0x0

    .line 24
    const/4 v6, 0x2

    .line 25
    invoke-direct {v3, v4, v5, v6, v5}, Landroidx/compose/ui/text/f;-><init>(Ljava/lang/String;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 28
    invoke-static {p1, v3}, Landroidx/compose/ui/semantics/h0;->M1(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/text/f;)V

    .line 31
    new-instance v3, Landroidx/compose/ui/text/f;

    .line 33
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->toString()Ljava/lang/String;

    .line 36
    move-result-object v4

    .line 37
    invoke-direct {v3, v4, v5, v6, v5}, Landroidx/compose/ui/text/f;-><init>(Ljava/lang/String;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 40
    invoke-static {p1, v3}, Landroidx/compose/ui/semantics/h0;->H1(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/text/f;)V

    .line 43
    invoke-static {p1, v1, v2}, Landroidx/compose/ui/semantics/h0;->h2(Landroidx/compose/ui/semantics/k0;J)V

    .line 46
    iget-object v3, p0, Landroidx/compose/foundation/text/input/internal/j6;->s:Landroidx/compose/foundation/text/input/internal/n7;

    .line 48
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/n7;->t()Landroidx/compose/ui/text/t4;

    .line 51
    move-result-object v3

    .line 52
    invoke-static {p1, v3}, Landroidx/compose/ui/semantics/h0;->g2(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/text/t4;)V

    .line 55
    new-instance v3, Landroidx/compose/ui/semantics/j;

    .line 57
    iget-object v4, p0, Landroidx/compose/foundation/text/input/internal/j6;->s:Landroidx/compose/foundation/text/input/internal/n7;

    .line 59
    invoke-virtual {v4}, Landroidx/compose/foundation/text/input/internal/n7;->v()Z

    .line 62
    move-result v4

    .line 63
    invoke-direct {v3, v4}, Landroidx/compose/ui/semantics/j;-><init>(Z)V

    .line 66
    invoke-static {p1, v3}, Landroidx/compose/ui/semantics/h0;->N1(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/semantics/j;)V

    .line 69
    iget-boolean v3, p0, Landroidx/compose/foundation/text/input/internal/j6;->w:Z

    .line 71
    if-nez v3, :cond_0

    .line 73
    invoke-static {p1}, Landroidx/compose/ui/semantics/h0;->n(Landroidx/compose/ui/semantics/k0;)V

    .line 76
    :cond_0
    iget-boolean v3, p0, Landroidx/compose/foundation/text/input/internal/j6;->C:Z

    .line 78
    if-eqz v3, :cond_1

    .line 80
    invoke-static {p1}, Landroidx/compose/ui/semantics/h0;->l1(Landroidx/compose/ui/semantics/k0;)V

    .line 83
    :cond_1
    iget-boolean v3, p0, Landroidx/compose/foundation/text/input/internal/j6;->w:Z

    .line 85
    const/4 v4, 0x1

    .line 86
    if-eqz v3, :cond_2

    .line 88
    iget-boolean v3, p0, Landroidx/compose/foundation/text/input/internal/j6;->x:Z

    .line 90
    if-nez v3, :cond_2

    .line 92
    move v3, v4

    .line 93
    goto :goto_0

    .line 94
    :cond_2
    const/4 v3, 0x0

    .line 95
    :goto_0
    invoke-static {p1, v3}, Landroidx/compose/ui/semantics/h0;->G1(Landroidx/compose/ui/semantics/k0;Z)V

    .line 98
    sget-object v6, Landroidx/compose/ui/autofill/x;->a:Landroidx/compose/ui/autofill/x$a;

    .line 100
    invoke-virtual {v6}, Landroidx/compose/ui/autofill/x$a;->d()Landroidx/compose/ui/autofill/x;

    .line 103
    move-result-object v6

    .line 104
    invoke-static {p1, v6}, Landroidx/compose/ui/semantics/h0;->C1(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/autofill/x;)V

    .line 107
    sget-object v6, Landroidx/compose/ui/autofill/b0;->a:Landroidx/compose/ui/autofill/b0$a;

    .line 109
    invoke-static {v6, v0}, Landroidx/compose/ui/autofill/c0;->e(Landroidx/compose/ui/autofill/b0$a;Ljava/lang/CharSequence;)Landroidx/compose/ui/autofill/b0;

    .line 112
    move-result-object v0

    .line 113
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->I1(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/autofill/b0;)V

    .line 116
    new-instance v0, Landroidx/compose/foundation/text/input/internal/t5;

    .line 118
    invoke-direct {v0, v3, p0}, Landroidx/compose/foundation/text/input/internal/t5;-><init>(ZLandroidx/compose/foundation/text/input/internal/j6;)V

    .line 121
    invoke-static {p1, v5, v0, v4, v5}, Landroidx/compose/ui/semantics/h0;->Y0(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 124
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->y:Landroidx/compose/foundation/text/m5;

    .line 126
    invoke-virtual {v0}, Landroidx/compose/foundation/text/m5;->v()I

    .line 129
    move-result v0

    .line 130
    sget-object v6, Landroidx/compose/ui/text/input/b0;->b:Landroidx/compose/ui/text/input/b0$a;

    .line 132
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 135
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->c()I

    .line 138
    move-result v7

    .line 139
    if-ne v0, v7, :cond_3

    .line 141
    sget-object v0, Landroidx/compose/ui/autofill/z;->a:Landroidx/compose/ui/autofill/z$a;

    .line 143
    invoke-virtual {v0}, Landroidx/compose/ui/autofill/z$a;->p()Landroidx/compose/ui/autofill/z;

    .line 146
    move-result-object v0

    .line 147
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->E1(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/autofill/z;)V

    .line 150
    goto :goto_1

    .line 151
    :cond_3
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 154
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->f()I

    .line 157
    move-result v7

    .line 158
    if-ne v0, v7, :cond_4

    .line 160
    sget-object v0, Landroidx/compose/ui/autofill/z;->a:Landroidx/compose/ui/autofill/z$a;

    .line 162
    invoke-virtual {v0}, Landroidx/compose/ui/autofill/z$a;->t()Landroidx/compose/ui/autofill/z;

    .line 165
    move-result-object v0

    .line 166
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->E1(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/autofill/z;)V

    .line 169
    goto :goto_1

    .line 170
    :cond_4
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 173
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->e()I

    .line 176
    move-result v7

    .line 177
    if-ne v0, v7, :cond_5

    .line 179
    sget-object v0, Landroidx/compose/ui/autofill/z;->a:Landroidx/compose/ui/autofill/z$a;

    .line 181
    invoke-virtual {v0}, Landroidx/compose/ui/autofill/z$a;->t()Landroidx/compose/ui/autofill/z;

    .line 184
    move-result-object v0

    .line 185
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->E1(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/autofill/z;)V

    .line 188
    goto :goto_1

    .line 189
    :cond_5
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 192
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->g()I

    .line 195
    move-result v6

    .line 196
    if-ne v0, v6, :cond_6

    .line 198
    sget-object v0, Landroidx/compose/ui/autofill/z;->a:Landroidx/compose/ui/autofill/z$a;

    .line 200
    invoke-virtual {v0}, Landroidx/compose/ui/autofill/z$a;->C()Landroidx/compose/ui/autofill/z;

    .line 203
    move-result-object v0

    .line 204
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->E1(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/autofill/z;)V

    .line 207
    :cond_6
    :goto_1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/c6;

    .line 209
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/input/internal/c6;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 212
    invoke-static {p1, v5, v0, v4, v5}, Landroidx/compose/ui/semantics/h0;->r0(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 215
    if-eqz v3, :cond_7

    .line 217
    new-instance v0, Landroidx/compose/foundation/text/input/internal/d6;

    .line 219
    invoke-direct {v0, v3, p0}, Landroidx/compose/foundation/text/input/internal/d6;-><init>(ZLandroidx/compose/foundation/text/input/internal/j6;)V

    .line 222
    invoke-static {p1, v5, v0, v4, v5}, Landroidx/compose/ui/semantics/h0;->f2(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 225
    new-instance v0, Landroidx/compose/foundation/text/input/internal/e6;

    .line 227
    invoke-direct {v0, v3, p0}, Landroidx/compose/foundation/text/input/internal/e6;-><init>(ZLandroidx/compose/foundation/text/input/internal/j6;)V

    .line 230
    invoke-static {p1, v5, v0, v4, v5}, Landroidx/compose/ui/semantics/h0;->G0(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 233
    :cond_7
    new-instance v0, Landroidx/compose/foundation/text/input/internal/f6;

    .line 235
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/input/internal/f6;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 238
    invoke-static {p1, v5, v0, v4, v5}, Landroidx/compose/ui/semantics/h0;->X1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V

    .line 241
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6;->y:Landroidx/compose/foundation/text/m5;

    .line 243
    invoke-virtual {v0}, Landroidx/compose/foundation/text/m5;->u()I

    .line 246
    move-result v7

    .line 247
    new-instance v9, Landroidx/compose/foundation/text/input/internal/g6;

    .line 249
    invoke-direct {v9, p0, v7}, Landroidx/compose/foundation/text/input/internal/g6;-><init>(Landroidx/compose/foundation/text/input/internal/j6;I)V

    .line 252
    const/4 v10, 0x2

    .line 253
    const/4 v11, 0x0

    .line 254
    const/4 v8, 0x0

    .line 255
    move-object v6, p1

    .line 256
    invoke-static/range {v6 .. v11}, Landroidx/compose/ui/semantics/h0;->a1(Landroidx/compose/ui/semantics/k0;ILjava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 259
    new-instance p1, Landroidx/compose/foundation/text/input/internal/h6;

    .line 261
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/input/internal/h6;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 264
    invoke-static {v6, v5, p1, v4, v5}, Landroidx/compose/ui/semantics/h0;->W0(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 267
    new-instance p1, Landroidx/compose/foundation/text/input/internal/i6;

    .line 269
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/input/internal/i6;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 272
    invoke-static {v6, v5, p1, v4, v5}, Landroidx/compose/ui/semantics/h0;->c1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 275
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 278
    move-result p1

    .line 279
    if-nez p1, :cond_8

    .line 281
    iget-boolean p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->C:Z

    .line 283
    if-nez p1, :cond_8

    .line 285
    new-instance p1, Landroidx/compose/foundation/text/input/internal/j5;

    .line 287
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/input/internal/j5;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 290
    invoke-static {v6, v5, p1, v4, v5}, Landroidx/compose/ui/semantics/h0;->j(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 293
    iget-boolean p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->w:Z

    .line 295
    if-eqz p1, :cond_8

    .line 297
    iget-boolean p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->x:Z

    .line 299
    if-nez p1, :cond_8

    .line 301
    new-instance p1, Landroidx/compose/foundation/text/input/internal/k5;

    .line 303
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/input/internal/k5;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 306
    invoke-static {v6, v5, p1, v4, v5}, Landroidx/compose/ui/semantics/h0;->l(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 309
    :cond_8
    if-eqz v3, :cond_9

    .line 311
    new-instance p1, Landroidx/compose/foundation/text/input/internal/b6;

    .line 313
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/input/internal/b6;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 316
    invoke-static {v6, v5, p1, v4, v5}, Landroidx/compose/ui/semantics/h0;->n1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 319
    :cond_9
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->v:Landroidx/compose/foundation/text/input/c;

    .line 321
    if-eqz p1, :cond_a

    .line 323
    invoke-interface {p1, v6}, Landroidx/compose/foundation/text/input/c;->w0(Landroidx/compose/ui/semantics/k0;)V

    .line 326
    :cond_a
    iget-boolean p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->w:Z

    .line 328
    if-eqz p1, :cond_b

    .line 330
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6;->E:Landroidx/compose/foundation/e3;

    .line 332
    invoke-virtual {p1, v6}, Landroidx/compose/foundation/e3;->w0(Landroidx/compose/ui/semantics/k0;)V

    .line 335
    :cond_b
    return-void
.end method
