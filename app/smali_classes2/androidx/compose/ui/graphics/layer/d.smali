.class public interface abstract Landroidx/compose/ui/graphics/layer/d;
.super Ljava/lang/Object;
.source "AndroidGraphicsLayer.android.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/graphics/layer/d$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a0\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0007\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008`\u0018\u0000 v2\u00020\u0001:\u0001vJ\'\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008\u0008\u0010\tJ!\u0010\r\u001a\u00020\u00072\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000c\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH&\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J@\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0017\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00070\u0019\u00a2\u0006\u0002\u0008\u001bH&\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H&\u00a2\u0006\u0004\u0008\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H&\u00a2\u0006\u0004\u0008\"\u0010#R\u0014\u0010\'\u001a\u00020$8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008%\u0010&R\u0014\u0010)\u001a\u00020$8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008(\u0010&R\u001c\u0010/\u001a\u00020*8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008+\u0010,\"\u0004\u0008-\u0010.R\u001c\u00104\u001a\u0002008&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00081\u0010&\"\u0004\u00082\u00103R\u001c\u0010:\u001a\u0002058&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00086\u00107\"\u0004\u00088\u00109R\u001c\u0010>\u001a\u00020;8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008<\u0010,\"\u0004\u0008=\u0010.R\u001e\u0010D\u001a\u0004\u0018\u00010?8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008@\u0010A\"\u0004\u0008B\u0010CR\u001c\u0010G\u001a\u0002058&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008E\u00107\"\u0004\u0008F\u00109R\u001c\u0010J\u001a\u0002058&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008H\u00107\"\u0004\u0008I\u00109R\u001c\u0010M\u001a\u0002058&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008K\u00107\"\u0004\u0008L\u00109R\u001c\u0010P\u001a\u0002058&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008N\u00107\"\u0004\u0008O\u00109R\u001c\u0010S\u001a\u0002058&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008Q\u00107\"\u0004\u0008R\u00109R\u001c\u0010W\u001a\u00020T8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008U\u0010&\"\u0004\u0008V\u00103R\u001c\u0010Z\u001a\u00020T8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008X\u0010&\"\u0004\u0008Y\u00103R\u001c\u0010]\u001a\u0002058&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008[\u00107\"\u0004\u0008\\\u00109R\u001c\u0010_\u001a\u0002058&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0003\u00107\"\u0004\u0008^\u00109R\u001c\u0010a\u001a\u0002058&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0004\u00107\"\u0004\u0008`\u00109R\u001c\u0010d\u001a\u0002058&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008b\u00107\"\u0004\u0008c\u00109R\u001c\u0010j\u001a\u00020e8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008f\u0010g\"\u0004\u0008h\u0010iR\u001e\u0010p\u001a\u0004\u0018\u00010k8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008l\u0010m\"\u0004\u0008n\u0010oR\u001c\u0010s\u001a\u00020e8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008q\u0010g\"\u0004\u0008r\u0010iR\u0014\u0010u\u001a\u00020e8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008t\u0010gR\u0014\u0010w\u001a\u00020e8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008v\u0010g\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006x\u00c0\u0006\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/layer/d;",
        "",
        "",
        "x",
        "y",
        "Landroidx/compose/ui/unit/v;",
        "size",
        "",
        "H",
        "(IIJ)V",
        "Landroid/graphics/Outline;",
        "outline",
        "outlineSize",
        "o",
        "(Landroid/graphics/Outline;J)V",
        "Landroidx/compose/ui/graphics/z1;",
        "canvas",
        "w",
        "(Landroidx/compose/ui/graphics/z1;)V",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "Landroidx/compose/ui/graphics/layer/c;",
        "layer",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "z",
        "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/graphics/layer/c;Lkotlin/jvm/functions/Function1;)V",
        "c",
        "()V",
        "Landroid/graphics/Matrix;",
        "j",
        "()Landroid/graphics/Matrix;",
        "",
        "e",
        "()J",
        "layerId",
        "L",
        "ownerId",
        "Landroidx/compose/ui/graphics/layer/b;",
        "G",
        "()I",
        "O",
        "(I)V",
        "compositingStrategy",
        "Lo0/g;",
        "J",
        "M",
        "(J)V",
        "pivotOffset",
        "",
        "getAlpha",
        "()F",
        "setAlpha",
        "(F)V",
        "alpha",
        "Landroidx/compose/ui/graphics/n1;",
        "h",
        "f",
        "blendMode",
        "Landroidx/compose/ui/graphics/i2;",
        "g",
        "()Landroidx/compose/ui/graphics/i2;",
        "k",
        "(Landroidx/compose/ui/graphics/i2;)V",
        "colorFilter",
        "C",
        "A",
        "scaleX",
        "I",
        "D",
        "scaleY",
        "v",
        "F",
        "translationX",
        "u",
        "n",
        "translationY",
        "f0",
        "U",
        "shadowElevation",
        "Landroidx/compose/ui/graphics/h2;",
        "k0",
        "m0",
        "ambientShadowColor",
        "N",
        "o0",
        "spotShadowColor",
        "E",
        "r",
        "rotationX",
        "s",
        "rotationY",
        "t",
        "rotationZ",
        "p",
        "q",
        "cameraDistance",
        "",
        "d",
        "()Z",
        "Q",
        "(Z)V",
        "clip",
        "Landroidx/compose/ui/graphics/x4;",
        "m",
        "()Landroidx/compose/ui/graphics/x4;",
        "B",
        "(Landroidx/compose/ui/graphics/x4;)V",
        "renderEffect",
        "i",
        "K",
        "isInvalidated",
        "l",
        "supportsSoftwareRendering",
        "a",
        "hasDisplayList",
        "ui-graphics"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Landroidx/compose/ui/graphics/layer/d$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/layer/d$a;->a:Landroidx/compose/ui/graphics/layer/d$a;

    .line 3
    sput-object v0, Landroidx/compose/ui/graphics/layer/d;->a:Landroidx/compose/ui/graphics/layer/d$a;

    .line 5
    return-void
.end method


# virtual methods
.method public abstract A(F)V
.end method

.method public abstract B(Landroidx/compose/ui/graphics/x4;)V
    .param p1    # Landroidx/compose/ui/graphics/x4;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method

.method public abstract C()F
.end method

.method public abstract D(F)V
.end method

.method public abstract E()F
.end method

.method public abstract F(F)V
.end method

.method public abstract G()I
.end method

.method public abstract H(IIJ)V
.end method

.method public abstract I()F
.end method

.method public abstract J()J
.end method

.method public abstract K(Z)V
.end method

.method public abstract L()J
.end method

.method public abstract M(J)V
.end method

.method public abstract N()J
.end method

.method public abstract O(I)V
.end method

.method public abstract Q(Z)V
.end method

.method public abstract U(F)V
.end method

.method public a()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public abstract c()V
.end method

.method public abstract d()Z
.end method

.method public abstract e()J
.end method

.method public abstract f(I)V
.end method

.method public abstract f0()F
.end method

.method public abstract g()Landroidx/compose/ui/graphics/i2;
    .annotation build Lqd/m;
    .end annotation
.end method

.method public abstract getAlpha()F
.end method

.method public abstract h()I
.end method

.method public abstract i()Z
.end method

.method public abstract j()Landroid/graphics/Matrix;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract k(Landroidx/compose/ui/graphics/i2;)V
    .param p1    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method

.method public abstract k0()J
.end method

.method public l()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public abstract m()Landroidx/compose/ui/graphics/x4;
    .annotation build Lqd/m;
    .end annotation
.end method

.method public abstract m0(J)V
.end method

.method public abstract n(F)V
.end method

.method public abstract o(Landroid/graphics/Outline;J)V
    .param p1    # Landroid/graphics/Outline;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method

.method public abstract o0(J)V
.end method

.method public abstract p()F
.end method

.method public abstract q(F)V
.end method

.method public abstract r(F)V
.end method

.method public abstract s(F)V
.end method

.method public abstract setAlpha(F)V
.end method

.method public abstract t(F)V
.end method

.method public abstract u()F
.end method

.method public abstract v()F
.end method

.method public abstract w(Landroidx/compose/ui/graphics/z1;)V
    .param p1    # Landroidx/compose/ui/graphics/z1;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract x()F
.end method

.method public abstract y()F
.end method

.method public abstract z(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/graphics/layer/c;Lkotlin/jvm/functions/Function1;)V
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/graphics/layer/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/compose/ui/unit/x;",
            "Landroidx/compose/ui/graphics/layer/c;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/drawscope/f;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation
.end method
