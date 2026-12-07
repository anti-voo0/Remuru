.class public final Landroidx/window/g;
.super Ljava/lang/Object;
.source "WindowProperties.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0010\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0006\u00a8\u0006\u0014"
    }
    d2 = {
        "Landroidx/window/g;",
        "",
        "<init>",
        "()V",
        "",
        "b",
        "Ljava/lang/String;",
        "PROPERTY_ACTIVITY_EMBEDDING_ALLOW_SYSTEM_OVERRIDE",
        "c",
        "PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED",
        "d",
        "PROPERTY_COMPAT_ALLOW_IGNORING_ORIENTATION_REQUEST_WHEN_LOOP_DETECTED",
        "e",
        "PROPERTY_COMPAT_ALLOW_MIN_ASPECT_RATIO_OVERRIDE",
        "f",
        "PROPERTY_COMPAT_ALLOW_RESIZEABLE_ACTIVITY_OVERRIDES",
        "g",
        "PROPERTY_COMPAT_ALLOW_USER_ASPECT_RATIO_OVERRIDE",
        "h",
        "PROPERTY_COMPAT_ALLOW_USER_ASPECT_RATIO_FULLSCREEN_OVERRIDE",
        "window_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Landroidx/window/g;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final c:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final d:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final e:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final f:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final g:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final h:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "android.window.PROPERTY_ACTIVITY_EMBEDDING_ALLOW_SYSTEM_OVERRIDE"

    sput-object v0, Landroidx/window/g;->b:Ljava/lang/String;

    const-string v0, "android.window.PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED"

    sput-object v0, Landroidx/window/g;->c:Ljava/lang/String;

    const-string v0, "android.window.PROPERTY_COMPAT_ALLOW_IGNORING_ORIENTATION_REQUEST_WHEN_LOOP_DETECTED"

    sput-object v0, Landroidx/window/g;->d:Ljava/lang/String;

    const-string v0, "android.window.PROPERTY_COMPAT_ALLOW_MIN_ASPECT_RATIO_OVERRIDE"

    sput-object v0, Landroidx/window/g;->e:Ljava/lang/String;

    const-string v0, "android.window.PROPERTY_COMPAT_ALLOW_RESIZEABLE_ACTIVITY_OVERRIDES"

    sput-object v0, Landroidx/window/g;->f:Ljava/lang/String;

    const-string v0, "android.window.PROPERTY_COMPAT_ALLOW_USER_ASPECT_RATIO_OVERRIDE"

    sput-object v0, Landroidx/window/g;->g:Ljava/lang/String;

    const-string v0, "android.window.PROPERTY_COMPAT_ALLOW_USER_ASPECT_RATIO_FULLSCREEN_OVERRIDE"

    sput-object v0, Landroidx/window/g;->h:Ljava/lang/String;

    .line 1
    new-instance v0, Landroidx/window/g;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/window/g;->a:Landroidx/window/g;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method
