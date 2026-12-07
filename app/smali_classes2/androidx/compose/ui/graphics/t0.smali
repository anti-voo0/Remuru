.class public final Landroidx/compose/ui/graphics/t0;
.super Ljava/lang/Object;
.source "AndroidPaint.android.kt"

# interfaces
.implements Landroidx/compose/ui/graphics/a4;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u0007\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0004\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0017\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\"\u0010\u0003\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\t\u0010\n\u001a\u0004\u0008\u000b\u0010\u0008\"\u0004\u0008\u000c\u0010\u0005R\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000fR\u001e\u0010\u0015\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018R.\u0010\"\u001a\u0004\u0018\u00010\u001a2\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001c\u0010\u001d\u001a\u0004\u0008\u001e\u0010\u001f\"\u0004\u0008 \u0010!R$\u0010(\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020#8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008$\u0010%\"\u0004\u0008&\u0010\'R$\u0010-\u001a\u00020)2\u0006\u0010\u001b\u001a\u00020)8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008*\u0010+\"\u0004\u0008\t\u0010,R$\u0010/\u001a\u00020.2\u0006\u0010/\u001a\u00020.8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u00080\u00101\"\u0004\u00082\u00103R$\u00108\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u00084\u00105\"\u0004\u00086\u00107R$\u0010<\u001a\u0002092\u0006\u0010\u001b\u001a\u0002098V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008:\u00105\"\u0004\u0008;\u00107R$\u0010?\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020#8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008=\u0010%\"\u0004\u0008>\u0010\'R$\u0010A\u001a\u00020@2\u0006\u0010\u001b\u001a\u00020@8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0017\u00105\"\u0004\u0008\u000e\u00107R$\u0010D\u001a\u00020B2\u0006\u0010\u001b\u001a\u00020B8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008C\u00105\"\u0004\u0008\u001c\u00107R$\u0010G\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020#8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008E\u0010%\"\u0004\u0008F\u0010\'R$\u0010J\u001a\u00020H2\u0006\u0010\u001b\u001a\u00020H8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008I\u00105\"\u0004\u0008\u0013\u00107R4\u0010O\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u00122\u000e\u0010\u001b\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u00128V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008K\u0010L\"\u0004\u0008M\u0010NR(\u0010T\u001a\u0004\u0018\u00010\u00162\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u00168V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008P\u0010Q\"\u0004\u0008R\u0010S\u00a8\u0006U"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/t0;",
        "Landroidx/compose/ui/graphics/a4;",
        "Landroid/graphics/Paint;",
        "internalPaint",
        "<init>",
        "(Landroid/graphics/Paint;)V",
        "()V",
        "m",
        "()Landroid/graphics/Paint;",
        "a",
        "Landroid/graphics/Paint;",
        "w",
        "x",
        "Landroidx/compose/ui/graphics/n1;",
        "b",
        "I",
        "_blendMode",
        "Landroid/graphics/Shader;",
        "Landroidx/compose/ui/graphics/Shader;",
        "c",
        "Landroid/graphics/Shader;",
        "internalShader",
        "Landroidx/compose/ui/graphics/i2;",
        "d",
        "Landroidx/compose/ui/graphics/i2;",
        "internalColorFilter",
        "Landroidx/compose/ui/graphics/e4;",
        "value",
        "e",
        "Landroidx/compose/ui/graphics/e4;",
        "t",
        "()Landroidx/compose/ui/graphics/e4;",
        "s",
        "(Landroidx/compose/ui/graphics/e4;)V",
        "pathEffect",
        "",
        "getAlpha",
        "()F",
        "setAlpha",
        "(F)V",
        "alpha",
        "",
        "p",
        "()Z",
        "(Z)V",
        "isAntiAlias",
        "Landroidx/compose/ui/graphics/h2;",
        "color",
        "l",
        "()J",
        "R",
        "(J)V",
        "h",
        "()I",
        "f",
        "(I)V",
        "blendMode",
        "Landroidx/compose/ui/graphics/c4;",
        "r",
        "q",
        "style",
        "getStrokeWidth",
        "setStrokeWidth",
        "strokeWidth",
        "Landroidx/compose/ui/graphics/n5;",
        "strokeCap",
        "Landroidx/compose/ui/graphics/o5;",
        "i",
        "strokeJoin",
        "j",
        "o",
        "strokeMiterLimit",
        "Landroidx/compose/ui/graphics/c3;",
        "v",
        "filterQuality",
        "n",
        "()Landroid/graphics/Shader;",
        "u",
        "(Landroid/graphics/Shader;)V",
        "shader",
        "g",
        "()Landroidx/compose/ui/graphics/i2;",
        "k",
        "(Landroidx/compose/ui/graphics/i2;)V",
        "colorFilter",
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
.field public static final f:I = 0x8


# instance fields
.field private a:Landroid/graphics/Paint;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:I

.field private c:Landroid/graphics/Shader;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private d:Landroidx/compose/ui/graphics/i2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private e:Landroidx/compose/ui/graphics/e4;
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

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 5
    invoke-static {}, Landroidx/compose/ui/graphics/u0;->n()Landroid/graphics/Paint;

    move-result-object v0

    invoke-direct {p0, v0}, Landroidx/compose/ui/graphics/t0;-><init>(Landroid/graphics/Paint;)V

    return-void
.end method

.method public constructor <init>(Landroid/graphics/Paint;)V
    .locals 0
    .param p1    # Landroid/graphics/Paint;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/compose/ui/graphics/t0;->a:Landroid/graphics/Paint;

    .line 2
    sget-object p1, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->B()I

    move-result p1

    .line 4
    iput p1, p0, Landroidx/compose/ui/graphics/t0;->b:I

    return-void
.end method


# virtual methods
.method public R(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->a:Landroid/graphics/Paint;

    .line 3
    invoke-static {v0, p1, p2}, Landroidx/compose/ui/graphics/u0;->r(Landroid/graphics/Paint;J)V

    .line 6
    return-void
.end method

.method public a(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->a:Landroid/graphics/Paint;

    .line 3
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 6
    return-void
.end method

.method public b(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->a:Landroid/graphics/Paint;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/u0;->w(Landroid/graphics/Paint;I)V

    .line 6
    return-void
.end method

.method public c(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->a:Landroid/graphics/Paint;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/u0;->t(Landroid/graphics/Paint;I)V

    .line 6
    return-void
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->a:Landroid/graphics/Paint;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/graphics/u0;->i(Landroid/graphics/Paint;)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public e(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->a:Landroid/graphics/Paint;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/u0;->x(Landroid/graphics/Paint;I)V

    .line 6
    return-void
.end method

.method public f(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/t0;->b:I

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Landroidx/compose/ui/graphics/t0;->b:I

    .line 8
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->a:Landroid/graphics/Paint;

    .line 10
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/u0;->q(Landroid/graphics/Paint;I)V

    .line 13
    return-void
.end method

.method public g()Landroidx/compose/ui/graphics/i2;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->d:Landroidx/compose/ui/graphics/i2;

    .line 3
    return-object v0
.end method

.method public getAlpha()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->a:Landroid/graphics/Paint;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/graphics/u0;->d(Landroid/graphics/Paint;)F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getStrokeWidth()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->a:Landroid/graphics/Paint;

    .line 3
    invoke-virtual {v0}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public h()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/t0;->b:I

    .line 3
    return v0
.end method

.method public i()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->a:Landroid/graphics/Paint;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/graphics/u0;->j(Landroid/graphics/Paint;)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public j()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->a:Landroid/graphics/Paint;

    .line 3
    invoke-virtual {v0}, Landroid/graphics/Paint;->getStrokeMiter()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public k(Landroidx/compose/ui/graphics/i2;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/graphics/t0;->d:Landroidx/compose/ui/graphics/i2;

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->a:Landroid/graphics/Paint;

    .line 5
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/u0;->s(Landroid/graphics/Paint;Landroidx/compose/ui/graphics/i2;)V

    .line 8
    return-void
.end method

.method public l()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->a:Landroid/graphics/Paint;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/graphics/u0;->f(Landroid/graphics/Paint;)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public m()Landroid/graphics/Paint;
    .locals 1
    .annotation runtime Lkotlin/Deprecated;
        message = "Use [nativePaint] extension instead"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "nativePaint"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->a:Landroid/graphics/Paint;

    .line 3
    return-object v0
.end method

.method public n()Landroid/graphics/Shader;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->c:Landroid/graphics/Shader;

    .line 3
    return-object v0
.end method

.method public o(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->a:Landroid/graphics/Paint;

    .line 3
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setStrokeMiter(F)V

    .line 6
    return-void
.end method

.method public p()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->a:Landroid/graphics/Paint;

    .line 3
    invoke-virtual {v0}, Landroid/graphics/Paint;->isAntiAlias()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public q(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->a:Landroid/graphics/Paint;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/u0;->A(Landroid/graphics/Paint;I)V

    .line 6
    return-void
.end method

.method public r()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->a:Landroid/graphics/Paint;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/graphics/u0;->m(Landroid/graphics/Paint;)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public s(Landroidx/compose/ui/graphics/e4;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/e4;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->a:Landroid/graphics/Paint;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/u0;->u(Landroid/graphics/Paint;Landroidx/compose/ui/graphics/e4;)V

    .line 6
    iput-object p1, p0, Landroidx/compose/ui/graphics/t0;->e:Landroidx/compose/ui/graphics/e4;

    .line 8
    return-void
.end method

.method public setAlpha(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->a:Landroid/graphics/Paint;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/u0;->o(Landroid/graphics/Paint;F)V

    .line 6
    return-void
.end method

.method public setStrokeWidth(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->a:Landroid/graphics/Paint;

    .line 3
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 6
    return-void
.end method

.method public t()Landroidx/compose/ui/graphics/e4;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->e:Landroidx/compose/ui/graphics/e4;

    .line 3
    return-object v0
.end method

.method public u(Landroid/graphics/Shader;)V
    .locals 1
    .param p1    # Landroid/graphics/Shader;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/graphics/t0;->c:Landroid/graphics/Shader;

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->a:Landroid/graphics/Paint;

    .line 5
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 8
    return-void
.end method

.method public v()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->a:Landroid/graphics/Paint;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/graphics/u0;->g(Landroid/graphics/Paint;)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final w()Landroid/graphics/Paint;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/t0;->a:Landroid/graphics/Paint;

    .line 3
    return-object v0
.end method

.method public final x(Landroid/graphics/Paint;)V
    .locals 0
    .param p1    # Landroid/graphics/Paint;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/graphics/t0;->a:Landroid/graphics/Paint;

    .line 3
    return-void
.end method
