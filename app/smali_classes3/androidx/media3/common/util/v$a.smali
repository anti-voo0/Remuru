.class final Landroidx/media3/common/util/v$a;
.super Ljava/lang/Object;
.source "GlProgram.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/util/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field private final b:I

.field private c:Ljava/nio/Buffer;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private d:I


# direct methods
.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/common/util/v$a;->a:Ljava/lang/String;

    .line 6
    iput p2, p0, Landroidx/media3/common/util/v$a;->b:I

    .line 8
    return-void
.end method

.method public static b(II)Landroidx/media3/common/util/v$a;
    .locals 12

    .prologue
    .line 1
    const/4 v1, 0x1

    .line 2
    new-array v2, v1, [I

    .line 4
    const v3, 0x8b8a

    .line 7
    const/4 v11, 0x0

    .line 8
    invoke-static {p0, v3, v2, v11}, Landroid/opengl/GLES20;->glGetProgramiv(II[II)V

    .line 11
    aget v2, v2, v11

    .line 13
    new-array v9, v2, [B

    .line 15
    new-array v3, v1, [I

    .line 17
    new-array v5, v1, [I

    .line 19
    new-array v7, v1, [I

    .line 21
    const/4 v8, 0x0

    .line 22
    const/4 v10, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    const/4 v6, 0x0

    .line 25
    move v0, p0

    .line 26
    move v1, p1

    .line 27
    invoke-static/range {v0 .. v10}, Landroid/opengl/GLES20;->glGetActiveAttrib(III[II[II[II[BI)V

    .line 30
    new-instance v1, Ljava/lang/String;

    .line 32
    invoke-static {v9}, Landroidx/media3/common/util/v;->a([B)I

    .line 35
    move-result v2

    .line 36
    invoke-direct {v1, v9, v11, v2}, Ljava/lang/String;-><init>([BII)V

    .line 39
    invoke-static {p0, v1}, Landroid/opengl/GLES20;->glGetAttribLocation(ILjava/lang/String;)I

    .line 42
    move-result v0

    .line 43
    new-instance v2, Landroidx/media3/common/util/v$a;

    .line 45
    invoke-direct {v2, v1, v0}, Landroidx/media3/common/util/v$a;-><init>(Ljava/lang/String;I)V

    .line 48
    return-object v2
.end method


# virtual methods
.method public a()V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/util/GlUtil$GlException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v5, p0, Landroidx/media3/common/util/v$a;->c:Ljava/nio/Buffer;

    .line 3
    const-string v0, "call setBuffer before bind"

    .line 5
    invoke-static {v5, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    const v0, 0x8892

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {v0, v1}, Landroid/opengl/GLES20;->glBindBuffer(II)V

    .line 15
    iget v0, p0, Landroidx/media3/common/util/v$a;->b:I

    .line 17
    iget v1, p0, Landroidx/media3/common/util/v$a;->d:I

    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v4, 0x0

    .line 21
    const/16 v2, 0x1406

    .line 23
    invoke-static/range {v0 .. v5}, Landroid/opengl/GLES20;->glVertexAttribPointer(IIIZILjava/nio/Buffer;)V

    .line 26
    iget v0, p0, Landroidx/media3/common/util/v$a;->b:I

    .line 28
    invoke-static {v0}, Landroid/opengl/GLES20;->glEnableVertexAttribArray(I)V

    .line 31
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->f()V

    .line 34
    return-void
.end method

.method public c([FI)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/media3/common/util/GlUtil;->k([F)Ljava/nio/FloatBuffer;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Landroidx/media3/common/util/v$a;->c:Ljava/nio/Buffer;

    .line 7
    iput p2, p0, Landroidx/media3/common/util/v$a;->d:I

    .line 9
    return-void
.end method
