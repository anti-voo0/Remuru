.class final Landroidx/media3/exoplayer/video/spherical/g;
.super Ljava/lang/Object;
.source "ProjectionRenderer.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/video/spherical/g$a;
    }
.end annotation


# static fields
.field private static final j:Ljava/lang/String;

.field private static final k:Ljava/lang/String;

.field private static final l:Ljava/lang/String;

.field private static final m:[F

.field private static final n:[F

.field private static final o:[F

.field private static final p:[F

.field private static final q:[F


# instance fields
.field private a:I

.field private b:Landroidx/media3/exoplayer/video/spherical/g$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private c:Landroidx/media3/exoplayer/video/spherical/g$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private d:Landroidx/media3/common/util/v;

.field private e:I

.field private f:I

.field private g:I

.field private h:I

.field private i:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const-string v0, "ProjectionRenderer"

    sput-object v0, Landroidx/media3/exoplayer/video/spherical/g;->j:Ljava/lang/String;

    const-string v0, "uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n"

    sput-object v0, Landroidx/media3/exoplayer/video/spherical/g;->k:Ljava/lang/String;

    const-string v0, "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n"

    sput-object v0, Landroidx/media3/exoplayer/video/spherical/g;->l:Ljava/lang/String;

    .line 1
    const/16 v0, 0x9

    .line 3
    new-array v1, v0, [F

    .line 5
    fill-array-data v1, :array_0

    .line 8
    sput-object v1, Landroidx/media3/exoplayer/video/spherical/g;->m:[F

    .line 10
    new-array v1, v0, [F

    .line 12
    fill-array-data v1, :array_1

    .line 15
    sput-object v1, Landroidx/media3/exoplayer/video/spherical/g;->n:[F

    .line 17
    new-array v1, v0, [F

    .line 19
    fill-array-data v1, :array_2

    .line 22
    sput-object v1, Landroidx/media3/exoplayer/video/spherical/g;->o:[F

    .line 24
    new-array v1, v0, [F

    .line 26
    fill-array-data v1, :array_3

    .line 29
    sput-object v1, Landroidx/media3/exoplayer/video/spherical/g;->p:[F

    .line 31
    new-array v0, v0, [F

    .line 33
    fill-array-data v0, :array_4

    .line 36
    sput-object v0, Landroidx/media3/exoplayer/video/spherical/g;->q:[F

    .line 38
    return-void

    .line 5
    :array_0
    .array-data 4
        0x3f800000    # 1.0f
        0x0
        0x0
        0x0
        -0x40800000    # -1.0f
        0x0
        0x0
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
    .end array-data

    .line 12
    :array_1
    .array-data 4
        0x3f800000    # 1.0f
        0x0
        0x0
        0x0
        -0x41000000    # -0.5f
        0x0
        0x0
        0x3f000000    # 0.5f
        0x3f800000    # 1.0f
    .end array-data

    .line 19
    :array_2
    .array-data 4
        0x3f800000    # 1.0f
        0x0
        0x0
        0x0
        -0x41000000    # -0.5f
        0x0
        0x0
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
    .end array-data

    .line 26
    :array_3
    .array-data 4
        0x3f000000    # 0.5f
        0x0
        0x0
        0x0
        -0x40800000    # -1.0f
        0x0
        0x0
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
    .end array-data

    .line 33
    :array_4
    .array-data 4
        0x3f000000    # 0.5f
        0x0
        0x0
        0x0
        -0x40800000    # -1.0f
        0x0
        0x3f000000    # 0.5f
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
    .end array-data
.end method

.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static c(Landroidx/media3/exoplayer/video/spherical/e;)Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/spherical/e;->a:Landroidx/media3/exoplayer/video/spherical/e$b;

    .line 3
    iget-object p0, p0, Landroidx/media3/exoplayer/video/spherical/e;->b:Landroidx/media3/exoplayer/video/spherical/e$b;

    .line 5
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/spherical/e$b;->b()I

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x1

    .line 11
    if-ne v1, v3, :cond_0

    .line 13
    invoke-virtual {v0, v2}, Landroidx/media3/exoplayer/video/spherical/e$b;->a(I)Landroidx/media3/exoplayer/video/spherical/e$c;

    .line 16
    move-result-object v0

    .line 17
    iget v0, v0, Landroidx/media3/exoplayer/video/spherical/e$c;->a:I

    .line 19
    if-nez v0, :cond_0

    .line 21
    invoke-virtual {p0}, Landroidx/media3/exoplayer/video/spherical/e$b;->b()I

    .line 24
    move-result v0

    .line 25
    if-ne v0, v3, :cond_0

    .line 27
    invoke-virtual {p0, v2}, Landroidx/media3/exoplayer/video/spherical/e$b;->a(I)Landroidx/media3/exoplayer/video/spherical/e$c;

    .line 30
    move-result-object p0

    .line 31
    iget p0, p0, Landroidx/media3/exoplayer/video/spherical/e$c;->a:I

    .line 33
    if-nez p0, :cond_0

    .line 35
    return v3

    .line 36
    :cond_0
    return v2
.end method


# virtual methods
.method public a(I[FZ)V
    .locals 11

    .prologue
    .line 1
    const-string v1, "ProjectionRenderer"

    .line 3
    if-eqz p3, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/video/spherical/g;->c:Landroidx/media3/exoplayer/video/spherical/g$a;

    .line 7
    :goto_0
    move-object v2, v0

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/video/spherical/g;->b:Landroidx/media3/exoplayer/video/spherical/g$a;

    .line 11
    goto :goto_0

    .line 12
    :goto_1
    if-nez v2, :cond_1

    .line 14
    goto/16 :goto_6

    .line 16
    :cond_1
    iget v0, p0, Landroidx/media3/exoplayer/video/spherical/g;->a:I

    .line 18
    const/4 v3, 0x1

    .line 19
    if-ne v0, v3, :cond_3

    .line 21
    if-eqz p3, :cond_2

    .line 23
    sget-object p3, Landroidx/media3/exoplayer/video/spherical/g;->o:[F

    .line 25
    goto :goto_2

    .line 26
    :cond_2
    sget-object p3, Landroidx/media3/exoplayer/video/spherical/g;->n:[F

    .line 28
    goto :goto_2

    .line 29
    :cond_3
    const/4 v4, 0x2

    .line 30
    if-ne v0, v4, :cond_5

    .line 32
    if-eqz p3, :cond_4

    .line 34
    sget-object p3, Landroidx/media3/exoplayer/video/spherical/g;->q:[F

    .line 36
    goto :goto_2

    .line 37
    :cond_4
    sget-object p3, Landroidx/media3/exoplayer/video/spherical/g;->p:[F

    .line 39
    goto :goto_2

    .line 40
    :cond_5
    sget-object p3, Landroidx/media3/exoplayer/video/spherical/g;->m:[F

    .line 42
    :goto_2
    iget v0, p0, Landroidx/media3/exoplayer/video/spherical/g;->f:I

    .line 44
    const/4 v4, 0x0

    .line 45
    invoke-static {v0, v3, v4, p3, v4}, Landroid/opengl/GLES20;->glUniformMatrix3fv(IIZ[FI)V

    .line 48
    iget p3, p0, Landroidx/media3/exoplayer/video/spherical/g;->e:I

    .line 50
    invoke-static {p3, v3, v4, p2, v4}, Landroid/opengl/GLES20;->glUniformMatrix4fv(IIZ[FI)V

    .line 53
    const p2, 0x84c0

    .line 56
    invoke-static {p2}, Landroid/opengl/GLES20;->glActiveTexture(I)V

    .line 59
    const p2, 0x8d65

    .line 62
    invoke-static {p2, p1}, Landroid/opengl/GLES20;->glBindTexture(II)V

    .line 65
    iget p1, p0, Landroidx/media3/exoplayer/video/spherical/g;->i:I

    .line 67
    invoke-static {p1, v4}, Landroid/opengl/GLES20;->glUniform1i(II)V

    .line 70
    :try_start_0
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->f()V
    :try_end_0
    .catch Landroidx/media3/common/util/GlUtil$GlException; {:try_start_0 .. :try_end_0} :catch_0

    .line 73
    goto :goto_3

    .line 74
    :catch_0
    move-exception v0

    .line 75
    move-object p1, v0

    .line 76
    const-string p2, "Failed to bind uniforms"

    .line 78
    invoke-static {v1, p2, p1}, Landroidx/media3/common/util/c0;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 81
    :goto_3
    iget v5, p0, Landroidx/media3/exoplayer/video/spherical/g;->g:I

    .line 83
    const/16 v9, 0xc

    .line 85
    invoke-static {v2}, Landroidx/media3/exoplayer/video/spherical/g$a;->a(Landroidx/media3/exoplayer/video/spherical/g$a;)Ljava/nio/FloatBuffer;

    .line 88
    move-result-object v10

    .line 89
    const/4 v6, 0x3

    .line 90
    const/16 v7, 0x1406

    .line 92
    const/4 v8, 0x0

    .line 93
    invoke-static/range {v5 .. v10}, Landroid/opengl/GLES20;->glVertexAttribPointer(IIIZILjava/nio/Buffer;)V

    .line 96
    :try_start_1
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->f()V
    :try_end_1
    .catch Landroidx/media3/common/util/GlUtil$GlException; {:try_start_1 .. :try_end_1} :catch_1

    .line 99
    goto :goto_4

    .line 100
    :catch_1
    move-exception v0

    .line 101
    move-object p1, v0

    .line 102
    const-string p2, "Failed to load position data"

    .line 104
    invoke-static {v1, p2, p1}, Landroidx/media3/common/util/c0;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 107
    :goto_4
    iget v5, p0, Landroidx/media3/exoplayer/video/spherical/g;->h:I

    .line 109
    const/16 v9, 0x8

    .line 111
    invoke-static {v2}, Landroidx/media3/exoplayer/video/spherical/g$a;->b(Landroidx/media3/exoplayer/video/spherical/g$a;)Ljava/nio/FloatBuffer;

    .line 114
    move-result-object v10

    .line 115
    const/4 v6, 0x2

    .line 116
    const/16 v7, 0x1406

    .line 118
    const/4 v8, 0x0

    .line 119
    invoke-static/range {v5 .. v10}, Landroid/opengl/GLES20;->glVertexAttribPointer(IIIZILjava/nio/Buffer;)V

    .line 122
    :try_start_2
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->f()V
    :try_end_2
    .catch Landroidx/media3/common/util/GlUtil$GlException; {:try_start_2 .. :try_end_2} :catch_2

    .line 125
    goto :goto_5

    .line 126
    :catch_2
    move-exception v0

    .line 127
    move-object p1, v0

    .line 128
    const-string p2, "Failed to load texture data"

    .line 130
    invoke-static {v1, p2, p1}, Landroidx/media3/common/util/c0;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 133
    :goto_5
    invoke-static {v2}, Landroidx/media3/exoplayer/video/spherical/g$a;->c(Landroidx/media3/exoplayer/video/spherical/g$a;)I

    .line 136
    move-result p1

    .line 137
    invoke-static {v2}, Landroidx/media3/exoplayer/video/spherical/g$a;->d(Landroidx/media3/exoplayer/video/spherical/g$a;)I

    .line 140
    move-result p2

    .line 141
    invoke-static {p1, v4, p2}, Landroid/opengl/GLES20;->glDrawArrays(III)V

    .line 144
    :try_start_3
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->f()V
    :try_end_3
    .catch Landroidx/media3/common/util/GlUtil$GlException; {:try_start_3 .. :try_end_3} :catch_3

    .line 147
    goto :goto_6

    .line 148
    :catch_3
    move-exception v0

    .line 149
    move-object p1, v0

    .line 150
    const-string p2, "Failed to render"

    .line 152
    invoke-static {v1, p2, p1}, Landroidx/media3/common/util/c0;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 155
    :goto_6
    return-void
.end method

.method public b()V
    .locals 3

    .prologue
    .line 1
    :try_start_0
    new-instance v0, Landroidx/media3/common/util/v;

    .line 3
    const-string v1, "uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n"

    .line 5
    const-string v2, "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n"

    .line 7
    invoke-direct {v0, v1, v2}, Landroidx/media3/common/util/v;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    iput-object v0, p0, Landroidx/media3/exoplayer/video/spherical/g;->d:Landroidx/media3/common/util/v;

    .line 12
    const-string v1, "uMvpMatrix"

    .line 14
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/v;->l(Ljava/lang/String;)I

    .line 17
    move-result v0

    .line 18
    iput v0, p0, Landroidx/media3/exoplayer/video/spherical/g;->e:I

    .line 20
    iget-object v0, p0, Landroidx/media3/exoplayer/video/spherical/g;->d:Landroidx/media3/common/util/v;

    .line 22
    const-string v1, "uTexMatrix"

    .line 24
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/v;->l(Ljava/lang/String;)I

    .line 27
    move-result v0

    .line 28
    iput v0, p0, Landroidx/media3/exoplayer/video/spherical/g;->f:I

    .line 30
    iget-object v0, p0, Landroidx/media3/exoplayer/video/spherical/g;->d:Landroidx/media3/common/util/v;

    .line 32
    const-string v1, "aPosition"

    .line 34
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/v;->g(Ljava/lang/String;)I

    .line 37
    move-result v0

    .line 38
    iput v0, p0, Landroidx/media3/exoplayer/video/spherical/g;->g:I

    .line 40
    iget-object v0, p0, Landroidx/media3/exoplayer/video/spherical/g;->d:Landroidx/media3/common/util/v;

    .line 42
    const-string v1, "aTexCoords"

    .line 44
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/v;->g(Ljava/lang/String;)I

    .line 47
    move-result v0

    .line 48
    iput v0, p0, Landroidx/media3/exoplayer/video/spherical/g;->h:I

    .line 50
    iget-object v0, p0, Landroidx/media3/exoplayer/video/spherical/g;->d:Landroidx/media3/common/util/v;

    .line 52
    const-string v1, "uTexture"

    .line 54
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/v;->l(Ljava/lang/String;)I

    .line 57
    move-result v0

    .line 58
    iput v0, p0, Landroidx/media3/exoplayer/video/spherical/g;->i:I
    :try_end_0
    .catch Landroidx/media3/common/util/GlUtil$GlException; {:try_start_0 .. :try_end_0} :catch_0

    .line 60
    return-void

    .line 61
    :catch_0
    move-exception v0

    .line 62
    const-string v1, "ProjectionRenderer"

    .line 64
    const-string v2, "Failed to initialize the program"

    .line 66
    invoke-static {v1, v2, v0}, Landroidx/media3/common/util/c0;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 69
    return-void
.end method

.method public d(Landroidx/media3/exoplayer/video/spherical/e;)V
    .locals 3

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/media3/exoplayer/video/spherical/g;->c(Landroidx/media3/exoplayer/video/spherical/e;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget v0, p1, Landroidx/media3/exoplayer/video/spherical/e;->c:I

    .line 10
    iput v0, p0, Landroidx/media3/exoplayer/video/spherical/g;->a:I

    .line 12
    new-instance v0, Landroidx/media3/exoplayer/video/spherical/g$a;

    .line 14
    iget-object v1, p1, Landroidx/media3/exoplayer/video/spherical/e;->a:Landroidx/media3/exoplayer/video/spherical/e$b;

    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/video/spherical/e$b;->a(I)Landroidx/media3/exoplayer/video/spherical/e$c;

    .line 20
    move-result-object v1

    .line 21
    invoke-direct {v0, v1}, Landroidx/media3/exoplayer/video/spherical/g$a;-><init>(Landroidx/media3/exoplayer/video/spherical/e$c;)V

    .line 24
    iput-object v0, p0, Landroidx/media3/exoplayer/video/spherical/g;->b:Landroidx/media3/exoplayer/video/spherical/g$a;

    .line 26
    iget-boolean v1, p1, Landroidx/media3/exoplayer/video/spherical/e;->d:Z

    .line 28
    if-eqz v1, :cond_1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    new-instance v0, Landroidx/media3/exoplayer/video/spherical/g$a;

    .line 33
    iget-object p1, p1, Landroidx/media3/exoplayer/video/spherical/e;->b:Landroidx/media3/exoplayer/video/spherical/e$b;

    .line 35
    invoke-virtual {p1, v2}, Landroidx/media3/exoplayer/video/spherical/e$b;->a(I)Landroidx/media3/exoplayer/video/spherical/e$c;

    .line 38
    move-result-object p1

    .line 39
    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/video/spherical/g$a;-><init>(Landroidx/media3/exoplayer/video/spherical/e$c;)V

    .line 42
    :goto_0
    iput-object v0, p0, Landroidx/media3/exoplayer/video/spherical/g;->c:Landroidx/media3/exoplayer/video/spherical/g$a;

    .line 44
    return-void
.end method

.method public e()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/spherical/g;->d:Landroidx/media3/common/util/v;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    :try_start_0
    invoke-virtual {v0}, Landroidx/media3/common/util/v;->f()V
    :try_end_0
    .catch Landroidx/media3/common/util/GlUtil$GlException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    return-void

    .line 9
    :catch_0
    move-exception v0

    .line 10
    const-string v1, "ProjectionRenderer"

    .line 12
    const-string v2, "Failed to delete the shader program"

    .line 14
    invoke-static {v1, v2, v0}, Landroidx/media3/common/util/c0;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 17
    :cond_0
    return-void
.end method
