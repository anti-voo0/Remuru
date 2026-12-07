.class public interface abstract Landroidx/compose/ui/graphics/j3;
.super Ljava/lang/Object;
.source "GraphicsLayerScope.kt"

# interfaces
.implements Landroidx/compose/ui/unit/e;


# annotations
.annotation runtime Landroidx/compose/ui/layout/v2;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/graphics/j3$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008g\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u00020\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0003\u0010\u0004\"\u0004\u0008\u0005\u0010\u0006R\u001c\u0010\n\u001a\u00020\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0008\u0010\u0004\"\u0004\u0008\t\u0010\u0006R\u001c\u0010\r\u001a\u00020\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000b\u0010\u0004\"\u0004\u0008\u000c\u0010\u0006R\u001c\u0010\u0010\u001a\u00020\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000e\u0010\u0004\"\u0004\u0008\u000f\u0010\u0006R\u001c\u0010\u0013\u001a\u00020\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0011\u0010\u0004\"\u0004\u0008\u0012\u0010\u0006R\u001c\u0010\u0016\u001a\u00020\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0014\u0010\u0004\"\u0004\u0008\u0015\u0010\u0006R$\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0019\u0010\u001a\"\u0004\u0008\u001b\u0010\u001cR$\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00178V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001e\u0010\u001a\"\u0004\u0008\u001f\u0010\u001cR\u001c\u0010\"\u001a\u00020\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008 \u0010\u0004\"\u0004\u0008!\u0010\u0006R\u001c\u0010%\u001a\u00020\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008#\u0010\u0004\"\u0004\u0008$\u0010\u0006R\u001c\u0010(\u001a\u00020\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008&\u0010\u0004\"\u0004\u0008\'\u0010\u0006R\u001c\u0010+\u001a\u00020\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008)\u0010\u0004\"\u0004\u0008*\u0010\u0006R\u001c\u0010/\u001a\u00020,8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008-\u0010\u001a\"\u0004\u0008.\u0010\u001cR\u001c\u00105\u001a\u0002008&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00081\u00102\"\u0004\u00083\u00104R\"\u0010=\u001a\u0002068&@&X\u00a6\u000e\u00a2\u0006\u0012\u0012\u0004\u0008;\u0010<\u001a\u0004\u00087\u00108\"\u0004\u00089\u0010:R(\u0010D\u001a\u0004\u0018\u00010>2\u0008\u0010?\u001a\u0004\u0018\u00010>8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008@\u0010A\"\u0004\u0008B\u0010CR$\u0010J\u001a\u00020E2\u0006\u0010?\u001a\u00020E8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008F\u0010G\"\u0004\u0008H\u0010IR(\u0010P\u001a\u0004\u0018\u00010K2\u0008\u0010?\u001a\u0004\u0018\u00010K8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008L\u0010M\"\u0004\u0008N\u0010OR$\u0010R\u001a\u00020Q2\u0006\u0010R\u001a\u00020Q8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008S\u0010G\"\u0004\u0008T\u0010IR\u0014\u0010W\u001a\u00020U8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008V\u0010\u001a\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006X\u00c0\u0006\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/j3;",
        "Landroidx/compose/ui/unit/e;",
        "",
        "C",
        "()F",
        "A",
        "(F)V",
        "scaleX",
        "I",
        "D",
        "scaleY",
        "getAlpha",
        "setAlpha",
        "alpha",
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
        "ambientShadowColor",
        "k0",
        "()J",
        "m0",
        "(J)V",
        "spotShadowColor",
        "N",
        "o0",
        "E",
        "r",
        "rotationX",
        "x",
        "s",
        "rotationY",
        "y",
        "t",
        "rotationZ",
        "p",
        "q",
        "cameraDistance",
        "Landroidx/compose/ui/graphics/s5;",
        "b8",
        "D2",
        "transformOrigin",
        "Landroidx/compose/ui/graphics/j5;",
        "w4",
        "()Landroidx/compose/ui/graphics/j5;",
        "Y4",
        "(Landroidx/compose/ui/graphics/j5;)V",
        "shape",
        "",
        "d",
        "()Z",
        "Q",
        "(Z)V",
        "getClip$annotations",
        "()V",
        "clip",
        "Landroidx/compose/ui/graphics/x4;",
        "_",
        "m",
        "()Landroidx/compose/ui/graphics/x4;",
        "B",
        "(Landroidx/compose/ui/graphics/x4;)V",
        "renderEffect",
        "Landroidx/compose/ui/graphics/n1;",
        "h",
        "()I",
        "f",
        "(I)V",
        "blendMode",
        "Landroidx/compose/ui/graphics/i2;",
        "g",
        "()Landroidx/compose/ui/graphics/i2;",
        "k",
        "(Landroidx/compose/ui/graphics/i2;)V",
        "colorFilter",
        "Landroidx/compose/ui/graphics/y2;",
        "compositingStrategy",
        "V",
        "K",
        "Lo0/n;",
        "e",
        "size",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static synthetic A5(Landroidx/compose/ui/graphics/j3;Landroidx/compose/ui/unit/l;)Lo0/j;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/compose/ui/unit/e;->U4(Landroidx/compose/ui/unit/l;)Lo0/j;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic A7(Landroidx/compose/ui/graphics/j3;I)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    return-void
.end method

.method public static synthetic F8(Landroidx/compose/ui/graphics/j3;J)F
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/compose/ui/unit/o;->H(J)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic H9(Landroidx/compose/ui/graphics/j3;J)J
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/compose/ui/unit/e;->E5(J)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static synthetic Ka(Landroidx/compose/ui/graphics/j3;Landroidx/compose/ui/graphics/i2;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    return-void
.end method

.method public static synthetic L9(Landroidx/compose/ui/graphics/j3;I)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    return-void
.end method

.method public static synthetic La(Landroidx/compose/ui/graphics/j3;J)I
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/compose/ui/unit/e;->Ha(J)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic M5(Landroidx/compose/ui/graphics/j3;)Landroidx/compose/ui/graphics/i2;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    const/4 p0, 0x0

    .line 5
    return-object p0
.end method

.method public static synthetic O4(Landroidx/compose/ui/graphics/j3;J)J
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/compose/ui/unit/e;->O0(J)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static synthetic Q8(Landroidx/compose/ui/graphics/j3;)I
    .locals 0

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/compose/ui/graphics/j3;->V()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic U3(Landroidx/compose/ui/graphics/j3;F)J
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/compose/ui/unit/o;->i0(F)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static synthetic V7(Landroidx/compose/ui/graphics/j3;J)F
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/compose/ui/unit/e;->s8(J)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static Va(Landroidx/compose/ui/graphics/j3;)J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-static {}, Landroidx/compose/ui/graphics/k3;->b()J

    .line 7
    move-result-wide v0

    .line 8
    return-wide v0
.end method

.method public static W7(Landroidx/compose/ui/graphics/j3;)J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-static {}, Landroidx/compose/ui/graphics/k3;->b()J

    .line 7
    move-result-wide v0

    .line 8
    return-wide v0
.end method

.method public static synthetic X1(Landroidx/compose/ui/graphics/j3;J)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    return-void
.end method

.method public static synthetic Xa(Landroidx/compose/ui/graphics/j3;)I
    .locals 0

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/compose/ui/graphics/j3;->h()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic Y9(Landroidx/compose/ui/graphics/j3;F)J
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/compose/ui/unit/e;->I1(F)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static synthetic Z9(Landroidx/compose/ui/graphics/j3;I)J
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/compose/ui/unit/e;->F1(I)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static a6(Landroidx/compose/ui/graphics/j3;F)F
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/unit/e;->a()F

    .line 4
    move-result p0

    .line 5
    mul-float/2addr p0, p1

    .line 6
    return p0
.end method

.method public static synthetic f3(Landroidx/compose/ui/graphics/j3;Landroidx/compose/ui/graphics/x4;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    return-void
.end method

.method public static synthetic o4(Landroidx/compose/ui/graphics/j3;J)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    return-void
.end method

.method public static synthetic r5(Landroidx/compose/ui/graphics/j3;)Landroidx/compose/ui/graphics/x4;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    const/4 p0, 0x0

    .line 5
    return-object p0
.end method

.method public static synthetic vb(Landroidx/compose/ui/graphics/j3;)J
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/compose/ui/graphics/j3;->e()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public static synthetic w9(Landroidx/compose/ui/graphics/j3;F)I
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static y3(Landroidx/compose/ui/graphics/j3;F)F
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/unit/e;->a()F

    .line 4
    move-result p0

    .line 5
    div-float/2addr p1, p0

    .line 6
    return p1
.end method

.method public static synthetic z3(Landroidx/compose/ui/graphics/j3;I)F
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/compose/ui/unit/e;->I4(I)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public abstract A(F)V
.end method

.method public B(Landroidx/compose/ui/graphics/x4;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/x4;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public abstract C()F
.end method

.method public abstract D(F)V
.end method

.method public abstract D2(J)V
.end method

.method public abstract E()F
.end method

.method public abstract F(F)V
.end method

.method public abstract I()F
.end method

.method public K(I)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public N()J
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/ui/graphics/k3;->b()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public abstract Q(Z)V
.end method

.method public abstract U(F)V
.end method

.method public V()I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/y2;->b:Landroidx/compose/ui/graphics/y2$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/graphics/y2;->a()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public abstract Y4(Landroidx/compose/ui/graphics/j5;)V
    .param p1    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract b8()J
.end method

.method public abstract d()Z
.end method

.method public e()J
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lo0/n;->b:Lo0/n$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Lo0/n;->a()J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public f(I)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public abstract f0()F
.end method

.method public g()Landroidx/compose/ui/graphics/i2;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public abstract getAlpha()F
.end method

.method public h()I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->B()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public k(Landroidx/compose/ui/graphics/i2;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public k0()J
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/ui/graphics/k3;->b()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public m()Landroidx/compose/ui/graphics/x4;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public m0(J)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public abstract n(F)V
.end method

.method public o0(J)V
    .locals 0

    .prologue
    .line 1
    return-void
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

.method public abstract w4()Landroidx/compose/ui/graphics/j5;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract x()F
.end method

.method public abstract y()F
.end method
