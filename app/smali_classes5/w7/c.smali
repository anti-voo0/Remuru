.class public final Lw7/c;
.super Ljava/lang/Object;
.source "EasyFloatMessage.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0010\u000e\n\u0002\u0008\u0010\"\u0014\u0010\u0003\u001a\u00020\u00008\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0001\u0010\u0002\"\u0014\u0010\u0005\u001a\u00020\u00008\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010\u0002\"\u0014\u0010\u0007\u001a\u00020\u00008\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0002\"\u0014\u0010\t\u001a\u00020\u00008\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\u0002\"\u0014\u0010\u000b\u001a\u00020\u00008\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u0002\"\u0014\u0010\r\u001a\u00020\u00008\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\u0002\"\u0014\u0010\u000f\u001a\u00020\u00008\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u0002\u00a8\u0006\u0010"
    }
    d2 = {
        "",
        "a",
        "Ljava/lang/String;",
        "WARN_PERMISSION",
        "b",
        "WARN_NO_LAYOUT",
        "c",
        "WARN_UNINITIALIZED",
        "d",
        "WARN_REPEATED_TAG",
        "e",
        "WARN_CONTEXT_ACTIVITY",
        "f",
        "WARN_CONTEXT_REQUEST",
        "g",
        "WARN_ACTIVITY_NULL",
        "easyfloat_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x5,
        0x1
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Ljava/lang/String;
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


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "No permission exception. You need to turn on overlay permissions."

    sput-object v0, Lw7/c;->a:Ljava/lang/String;

    const-string v0, "No layout exception. You need to set up the layout file."

    sput-object v0, Lw7/c;->b:Ljava/lang/String;

    const-string v0, "Uninitialized exception. You need to initialize in the application."

    sput-object v0, Lw7/c;->c:Ljava/lang/String;

    const-string v0, "Tag exception. You need to set different EasyFloat tag."

    sput-object v0, Lw7/c;->d:Ljava/lang/String;

    const-string v0, "Context exception. Activity float need to pass in a activity context."

    sput-object v0, Lw7/c;->e:Ljava/lang/String;

    const-string v0, "Context exception. Request Permission need to pass in a activity context."

    sput-object v0, Lw7/c;->f:Ljava/lang/String;

    const-string v0, "Activity is null."

    sput-object v0, Lw7/c;->g:Ljava/lang/String;

    return-void
.end method
