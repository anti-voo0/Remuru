.class public final Landroidx/media3/common/util/t;
.super Ljava/lang/Object;
.source "EGLSurfaceTexture.java"

# interfaces
.implements Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;
.implements Ljava/lang/Runnable;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/common/util/t$b;,
        Landroidx/media3/common/util/t$a;
    }
.end annotation


# static fields
.field public static final h:I = 0x0

.field public static final i:I = 0x1

.field public static final j:I = 0x2

.field private static final k:I = 0x1

.field private static final l:I = 0x1

.field private static final m:[I

.field private static final n:I = 0x32c0


# instance fields
.field private final a:Landroid/os/Handler;

.field private final b:[I

.field private final c:Landroidx/media3/common/util/t$b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private d:Landroid/opengl/EGLDisplay;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private e:Landroid/opengl/EGLContext;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private f:Landroid/opengl/EGLSurface;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private g:Landroid/graphics/SurfaceTexture;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x11

    .line 3
    new-array v0, v0, [I

    .line 5
    fill-array-data v0, :array_0

    .line 8
    sput-object v0, Landroidx/media3/common/util/t;->m:[I

    .line 10
    return-void

    .line 5
    :array_0
    .array-data 4
        0x3040
        0x4
        0x3024
        0x8
        0x3023
        0x8
        0x3022
        0x8
        0x3021
        0x8
        0x3025
        0x0
        0x3027
        0x3038
        0x3033
        0x4
        0x3038
    .end array-data
.end method

.method public constructor <init>(Landroid/os/Handler;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Landroidx/media3/common/util/t;-><init>(Landroid/os/Handler;Landroidx/media3/common/util/t$b;)V

    return-void
.end method

.method public constructor <init>(Landroid/os/Handler;Landroidx/media3/common/util/t$b;)V
    .locals 0
    .param p2    # Landroidx/media3/common/util/t$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/common/util/t;->a:Landroid/os/Handler;

    .line 4
    iput-object p2, p0, Landroidx/media3/common/util/t;->c:Landroidx/media3/common/util/t$b;

    const/4 p1, 0x1

    .line 5
    new-array p1, p1, [I

    iput-object p1, p0, Landroidx/media3/common/util/t;->b:[I

    return-void
.end method

.method private static a(Landroid/opengl/EGLDisplay;)Landroid/opengl/EGLConfig;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/util/GlUtil$GlException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    new-array v4, v0, [Landroid/opengl/EGLConfig;

    .line 4
    new-array v7, v0, [I

    .line 6
    sget-object v2, Landroidx/media3/common/util/t;->m:[I

    .line 8
    const/4 v6, 0x1

    .line 9
    const/4 v8, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v5, 0x0

    .line 12
    move-object v1, p0

    .line 13
    invoke-static/range {v1 .. v8}, Landroid/opengl/EGL14;->eglChooseConfig(Landroid/opengl/EGLDisplay;[II[Landroid/opengl/EGLConfig;II[II)Z

    .line 16
    move-result p0

    .line 17
    const/4 v1, 0x0

    .line 18
    if-eqz p0, :cond_0

    .line 20
    aget v2, v7, v1

    .line 22
    if-lez v2, :cond_0

    .line 24
    aget-object v2, v4, v1

    .line 26
    if-eqz v2, :cond_0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v0, v1

    .line 30
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 33
    move-result-object p0

    .line 34
    aget v2, v7, v1

    .line 36
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    move-result-object v2

    .line 40
    aget-object v3, v4, v1

    .line 42
    filled-new-array {p0, v2, v3}, [Ljava/lang/Object;

    .line 45
    move-result-object p0

    .line 46
    const-string v2, "eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s"

    .line 48
    invoke-static {v2, p0}, Landroidx/media3/common/util/r1;->V(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 51
    move-result-object p0

    .line 52
    invoke-static {v0, p0}, Landroidx/media3/common/util/GlUtil;->g(ZLjava/lang/String;)V

    .line 55
    aget-object p0, v4, v1

    .line 57
    return-object p0
.end method

.method private static b(Landroid/opengl/EGLDisplay;Landroid/opengl/EGLConfig;I)Landroid/opengl/EGLContext;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/util/GlUtil$GlException;
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x3038

    .line 3
    const/16 v1, 0x3098

    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x0

    .line 9
    if-nez p2, :cond_0

    .line 11
    new-array p2, v2, [I

    .line 13
    aput v1, p2, v5

    .line 15
    aput v3, p2, v4

    .line 17
    aput v0, p2, v3

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p2, 0x5

    .line 21
    new-array p2, p2, [I

    .line 23
    aput v1, p2, v5

    .line 25
    aput v3, p2, v4

    .line 27
    const/16 v1, 0x32c0

    .line 29
    aput v1, p2, v3

    .line 31
    aput v4, p2, v2

    .line 33
    const/4 v1, 0x4

    .line 34
    aput v0, p2, v1

    .line 36
    :goto_0
    sget-object v0, Landroid/opengl/EGL14;->EGL_NO_CONTEXT:Landroid/opengl/EGLContext;

    .line 38
    invoke-static {p0, p1, v0, p2, v5}, Landroid/opengl/EGL14;->eglCreateContext(Landroid/opengl/EGLDisplay;Landroid/opengl/EGLConfig;Landroid/opengl/EGLContext;[II)Landroid/opengl/EGLContext;

    .line 41
    move-result-object p0

    .line 42
    if-eqz p0, :cond_1

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move v4, v5

    .line 46
    :goto_1
    const-string p1, "eglCreateContext failed"

    .line 48
    invoke-static {v4, p1}, Landroidx/media3/common/util/GlUtil;->g(ZLjava/lang/String;)V

    .line 51
    return-object p0
.end method

.method private static c(Landroid/opengl/EGLDisplay;Landroid/opengl/EGLConfig;Landroid/opengl/EGLContext;I)Landroid/opengl/EGLSurface;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/util/GlUtil$GlException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p3, v0, :cond_0

    .line 4
    sget-object p1, Landroid/opengl/EGL14;->EGL_NO_SURFACE:Landroid/opengl/EGLSurface;

    .line 6
    goto :goto_2

    .line 7
    :cond_0
    const/16 v1, 0x3038

    .line 9
    const/4 v2, 0x5

    .line 10
    const/4 v3, 0x4

    .line 11
    const/4 v4, 0x3

    .line 12
    const/16 v5, 0x3056

    .line 14
    const/16 v6, 0x3057

    .line 16
    const/4 v7, 0x2

    .line 17
    const/4 v8, 0x0

    .line 18
    if-ne p3, v7, :cond_1

    .line 20
    const/4 p3, 0x7

    .line 21
    new-array p3, p3, [I

    .line 23
    aput v6, p3, v8

    .line 25
    aput v0, p3, v0

    .line 27
    aput v5, p3, v7

    .line 29
    aput v0, p3, v4

    .line 31
    const/16 v4, 0x32c0

    .line 33
    aput v4, p3, v3

    .line 35
    aput v0, p3, v2

    .line 37
    const/4 v2, 0x6

    .line 38
    aput v1, p3, v2

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    new-array p3, v2, [I

    .line 43
    aput v6, p3, v8

    .line 45
    aput v0, p3, v0

    .line 47
    aput v5, p3, v7

    .line 49
    aput v0, p3, v4

    .line 51
    aput v1, p3, v3

    .line 53
    :goto_0
    invoke-static {p0, p1, p3, v8}, Landroid/opengl/EGL14;->eglCreatePbufferSurface(Landroid/opengl/EGLDisplay;Landroid/opengl/EGLConfig;[II)Landroid/opengl/EGLSurface;

    .line 56
    move-result-object p1

    .line 57
    if-eqz p1, :cond_2

    .line 59
    goto :goto_1

    .line 60
    :cond_2
    move v0, v8

    .line 61
    :goto_1
    const-string p3, "eglCreatePbufferSurface failed"

    .line 63
    invoke-static {v0, p3}, Landroidx/media3/common/util/GlUtil;->g(ZLjava/lang/String;)V

    .line 66
    :goto_2
    invoke-static {p0, p1, p1, p2}, Landroid/opengl/EGL14;->eglMakeCurrent(Landroid/opengl/EGLDisplay;Landroid/opengl/EGLSurface;Landroid/opengl/EGLSurface;Landroid/opengl/EGLContext;)Z

    .line 69
    move-result p0

    .line 70
    const-string p2, "eglMakeCurrent failed"

    .line 72
    invoke-static {p0, p2}, Landroidx/media3/common/util/GlUtil;->g(ZLjava/lang/String;)V

    .line 75
    return-object p1
.end method

.method private d()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/t;->c:Landroidx/media3/common/util/t$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/media3/common/util/t$b;->a()V

    .line 8
    :cond_0
    return-void
.end method

.method private static e([I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/util/GlUtil$GlException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {v0, p0, v1}, Landroid/opengl/GLES20;->glGenTextures(I[II)V

    .line 6
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->f()V

    .line 9
    return-void
.end method

.method private static f()Landroid/opengl/EGLDisplay;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/util/GlUtil$GlException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Landroid/opengl/EGL14;->eglGetDisplay(I)Landroid/opengl/EGLDisplay;

    .line 5
    move-result-object v1

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    move v3, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v3, v0

    .line 12
    :goto_0
    const-string v4, "eglGetDisplay failed"

    .line 14
    invoke-static {v3, v4}, Landroidx/media3/common/util/GlUtil;->g(ZLjava/lang/String;)V

    .line 17
    const/4 v3, 0x2

    .line 18
    new-array v3, v3, [I

    .line 20
    invoke-static {v1, v3, v0, v3, v2}, Landroid/opengl/EGL14;->eglInitialize(Landroid/opengl/EGLDisplay;[II[II)Z

    .line 23
    move-result v0

    .line 24
    const-string v2, "eglInitialize failed"

    .line 26
    invoke-static {v0, v2}, Landroidx/media3/common/util/GlUtil;->g(ZLjava/lang/String;)V

    .line 29
    return-object v1
.end method


# virtual methods
.method public g()Landroid/graphics/SurfaceTexture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/t;->g:Landroid/graphics/SurfaceTexture;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    return-object v0
.end method

.method public h(I)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/util/GlUtil$GlException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/media3/common/util/t;->f()Landroid/opengl/EGLDisplay;

    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Landroidx/media3/common/util/t;->d:Landroid/opengl/EGLDisplay;

    .line 7
    invoke-static {v0}, Landroidx/media3/common/util/t;->a(Landroid/opengl/EGLDisplay;)Landroid/opengl/EGLConfig;

    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Landroidx/media3/common/util/t;->d:Landroid/opengl/EGLDisplay;

    .line 13
    invoke-static {v1, v0, p1}, Landroidx/media3/common/util/t;->b(Landroid/opengl/EGLDisplay;Landroid/opengl/EGLConfig;I)Landroid/opengl/EGLContext;

    .line 16
    move-result-object v1

    .line 17
    iput-object v1, p0, Landroidx/media3/common/util/t;->e:Landroid/opengl/EGLContext;

    .line 19
    iget-object v2, p0, Landroidx/media3/common/util/t;->d:Landroid/opengl/EGLDisplay;

    .line 21
    invoke-static {v2, v0, v1, p1}, Landroidx/media3/common/util/t;->c(Landroid/opengl/EGLDisplay;Landroid/opengl/EGLConfig;Landroid/opengl/EGLContext;I)Landroid/opengl/EGLSurface;

    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Landroidx/media3/common/util/t;->f:Landroid/opengl/EGLSurface;

    .line 27
    iget-object p1, p0, Landroidx/media3/common/util/t;->b:[I

    .line 29
    invoke-static {p1}, Landroidx/media3/common/util/t;->e([I)V

    .line 32
    new-instance p1, Landroid/graphics/SurfaceTexture;

    .line 34
    iget-object v0, p0, Landroidx/media3/common/util/t;->b:[I

    .line 36
    const/4 v1, 0x0

    .line 37
    aget v0, v0, v1

    .line 39
    invoke-direct {p1, v0}, Landroid/graphics/SurfaceTexture;-><init>(I)V

    .line 42
    iput-object p1, p0, Landroidx/media3/common/util/t;->g:Landroid/graphics/SurfaceTexture;

    .line 44
    invoke-virtual {p1, p0}, Landroid/graphics/SurfaceTexture;->setOnFrameAvailableListener(Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;)V

    .line 47
    return-void
.end method

.method public i()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/t;->a:Landroid/os/Handler;

    .line 3
    invoke-virtual {v0, p0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    :try_start_0
    iget-object v1, p0, Landroidx/media3/common/util/t;->g:Landroid/graphics/SurfaceTexture;

    .line 9
    if-eqz v1, :cond_0

    .line 11
    invoke-virtual {v1}, Landroid/graphics/SurfaceTexture;->release()V

    .line 14
    iget-object v1, p0, Landroidx/media3/common/util/t;->b:[I

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x1

    .line 18
    invoke-static {v3, v1, v2}, Landroid/opengl/GLES20;->glDeleteTextures(I[II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception v1

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    :goto_0
    iget-object v1, p0, Landroidx/media3/common/util/t;->d:Landroid/opengl/EGLDisplay;

    .line 26
    if-eqz v1, :cond_1

    .line 28
    sget-object v2, Landroid/opengl/EGL14;->EGL_NO_DISPLAY:Landroid/opengl/EGLDisplay;

    .line 30
    invoke-virtual {v1, v2}, Landroid/opengl/EGLDisplay;->equals(Ljava/lang/Object;)Z

    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_1

    .line 36
    iget-object v1, p0, Landroidx/media3/common/util/t;->d:Landroid/opengl/EGLDisplay;

    .line 38
    sget-object v2, Landroid/opengl/EGL14;->EGL_NO_SURFACE:Landroid/opengl/EGLSurface;

    .line 40
    sget-object v3, Landroid/opengl/EGL14;->EGL_NO_CONTEXT:Landroid/opengl/EGLContext;

    .line 42
    invoke-static {v1, v2, v2, v3}, Landroid/opengl/EGL14;->eglMakeCurrent(Landroid/opengl/EGLDisplay;Landroid/opengl/EGLSurface;Landroid/opengl/EGLSurface;Landroid/opengl/EGLContext;)Z

    .line 45
    :cond_1
    iget-object v1, p0, Landroidx/media3/common/util/t;->f:Landroid/opengl/EGLSurface;

    .line 47
    if-eqz v1, :cond_2

    .line 49
    sget-object v2, Landroid/opengl/EGL14;->EGL_NO_SURFACE:Landroid/opengl/EGLSurface;

    .line 51
    invoke-virtual {v1, v2}, Landroid/opengl/EGLSurface;->equals(Ljava/lang/Object;)Z

    .line 54
    move-result v1

    .line 55
    if-nez v1, :cond_2

    .line 57
    iget-object v1, p0, Landroidx/media3/common/util/t;->d:Landroid/opengl/EGLDisplay;

    .line 59
    iget-object v2, p0, Landroidx/media3/common/util/t;->f:Landroid/opengl/EGLSurface;

    .line 61
    invoke-static {v1, v2}, Landroid/opengl/EGL14;->eglDestroySurface(Landroid/opengl/EGLDisplay;Landroid/opengl/EGLSurface;)Z

    .line 64
    :cond_2
    iget-object v1, p0, Landroidx/media3/common/util/t;->e:Landroid/opengl/EGLContext;

    .line 66
    if-eqz v1, :cond_3

    .line 68
    iget-object v2, p0, Landroidx/media3/common/util/t;->d:Landroid/opengl/EGLDisplay;

    .line 70
    invoke-static {v2, v1}, Landroid/opengl/EGL14;->eglDestroyContext(Landroid/opengl/EGLDisplay;Landroid/opengl/EGLContext;)Z

    .line 73
    :cond_3
    invoke-static {}, Landroid/opengl/EGL14;->eglReleaseThread()Z

    .line 76
    iget-object v1, p0, Landroidx/media3/common/util/t;->d:Landroid/opengl/EGLDisplay;

    .line 78
    if-eqz v1, :cond_4

    .line 80
    sget-object v2, Landroid/opengl/EGL14;->EGL_NO_DISPLAY:Landroid/opengl/EGLDisplay;

    .line 82
    invoke-virtual {v1, v2}, Landroid/opengl/EGLDisplay;->equals(Ljava/lang/Object;)Z

    .line 85
    move-result v1

    .line 86
    if-nez v1, :cond_4

    .line 88
    iget-object v1, p0, Landroidx/media3/common/util/t;->d:Landroid/opengl/EGLDisplay;

    .line 90
    invoke-static {v1}, Landroid/opengl/EGL14;->eglTerminate(Landroid/opengl/EGLDisplay;)Z

    .line 93
    :cond_4
    iput-object v0, p0, Landroidx/media3/common/util/t;->d:Landroid/opengl/EGLDisplay;

    .line 95
    iput-object v0, p0, Landroidx/media3/common/util/t;->e:Landroid/opengl/EGLContext;

    .line 97
    iput-object v0, p0, Landroidx/media3/common/util/t;->f:Landroid/opengl/EGLSurface;

    .line 99
    iput-object v0, p0, Landroidx/media3/common/util/t;->g:Landroid/graphics/SurfaceTexture;

    .line 101
    return-void

    .line 102
    :goto_1
    iget-object v2, p0, Landroidx/media3/common/util/t;->d:Landroid/opengl/EGLDisplay;

    .line 104
    if-eqz v2, :cond_5

    .line 106
    sget-object v3, Landroid/opengl/EGL14;->EGL_NO_DISPLAY:Landroid/opengl/EGLDisplay;

    .line 108
    invoke-virtual {v2, v3}, Landroid/opengl/EGLDisplay;->equals(Ljava/lang/Object;)Z

    .line 111
    move-result v2

    .line 112
    if-nez v2, :cond_5

    .line 114
    iget-object v2, p0, Landroidx/media3/common/util/t;->d:Landroid/opengl/EGLDisplay;

    .line 116
    sget-object v3, Landroid/opengl/EGL14;->EGL_NO_SURFACE:Landroid/opengl/EGLSurface;

    .line 118
    sget-object v4, Landroid/opengl/EGL14;->EGL_NO_CONTEXT:Landroid/opengl/EGLContext;

    .line 120
    invoke-static {v2, v3, v3, v4}, Landroid/opengl/EGL14;->eglMakeCurrent(Landroid/opengl/EGLDisplay;Landroid/opengl/EGLSurface;Landroid/opengl/EGLSurface;Landroid/opengl/EGLContext;)Z

    .line 123
    :cond_5
    iget-object v2, p0, Landroidx/media3/common/util/t;->f:Landroid/opengl/EGLSurface;

    .line 125
    if-eqz v2, :cond_6

    .line 127
    sget-object v3, Landroid/opengl/EGL14;->EGL_NO_SURFACE:Landroid/opengl/EGLSurface;

    .line 129
    invoke-virtual {v2, v3}, Landroid/opengl/EGLSurface;->equals(Ljava/lang/Object;)Z

    .line 132
    move-result v2

    .line 133
    if-nez v2, :cond_6

    .line 135
    iget-object v2, p0, Landroidx/media3/common/util/t;->d:Landroid/opengl/EGLDisplay;

    .line 137
    iget-object v3, p0, Landroidx/media3/common/util/t;->f:Landroid/opengl/EGLSurface;

    .line 139
    invoke-static {v2, v3}, Landroid/opengl/EGL14;->eglDestroySurface(Landroid/opengl/EGLDisplay;Landroid/opengl/EGLSurface;)Z

    .line 142
    :cond_6
    iget-object v2, p0, Landroidx/media3/common/util/t;->e:Landroid/opengl/EGLContext;

    .line 144
    if-eqz v2, :cond_7

    .line 146
    iget-object v3, p0, Landroidx/media3/common/util/t;->d:Landroid/opengl/EGLDisplay;

    .line 148
    invoke-static {v3, v2}, Landroid/opengl/EGL14;->eglDestroyContext(Landroid/opengl/EGLDisplay;Landroid/opengl/EGLContext;)Z

    .line 151
    :cond_7
    invoke-static {}, Landroid/opengl/EGL14;->eglReleaseThread()Z

    .line 154
    iget-object v2, p0, Landroidx/media3/common/util/t;->d:Landroid/opengl/EGLDisplay;

    .line 156
    if-eqz v2, :cond_8

    .line 158
    sget-object v3, Landroid/opengl/EGL14;->EGL_NO_DISPLAY:Landroid/opengl/EGLDisplay;

    .line 160
    invoke-virtual {v2, v3}, Landroid/opengl/EGLDisplay;->equals(Ljava/lang/Object;)Z

    .line 163
    move-result v2

    .line 164
    if-nez v2, :cond_8

    .line 166
    iget-object v2, p0, Landroidx/media3/common/util/t;->d:Landroid/opengl/EGLDisplay;

    .line 168
    invoke-static {v2}, Landroid/opengl/EGL14;->eglTerminate(Landroid/opengl/EGLDisplay;)Z

    .line 171
    :cond_8
    iput-object v0, p0, Landroidx/media3/common/util/t;->d:Landroid/opengl/EGLDisplay;

    .line 173
    iput-object v0, p0, Landroidx/media3/common/util/t;->e:Landroid/opengl/EGLContext;

    .line 175
    iput-object v0, p0, Landroidx/media3/common/util/t;->f:Landroid/opengl/EGLSurface;

    .line 177
    iput-object v0, p0, Landroidx/media3/common/util/t;->g:Landroid/graphics/SurfaceTexture;

    .line 179
    throw v1
.end method

.method public onFrameAvailable(Landroid/graphics/SurfaceTexture;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/common/util/t;->a:Landroid/os/Handler;

    .line 3
    invoke-virtual {p1, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 6
    return-void
.end method

.method public run()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/util/t;->d()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/util/t;->g:Landroid/graphics/SurfaceTexture;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    :try_start_0
    invoke-virtual {v0}, Landroid/graphics/SurfaceTexture;->updateTexImage()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    :catch_0
    :cond_0
    return-void
.end method
