.class public interface abstract annotation Lpb/h;
.super Ljava/lang/Object;
.source "SchedulerSupport.java"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation runtime Ljava/lang/annotation/Documented;
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->RUNTIME:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->CONSTRUCTOR:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->METHOD:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->TYPE:Ljava/lang/annotation/ElementType;
    }
.end annotation


# static fields
.field public static final r0:Ljava/lang/String;

.field public static final s0:Ljava/lang/String;

.field public static final t0:Ljava/lang/String;

.field public static final u0:Ljava/lang/String;

.field public static final v0:Ljava/lang/String;

.field public static final w0:Ljava/lang/String;

.field public static final x0:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "io.reactivex:single"

    sput-object v0, Lpb/h;->x0:Ljava/lang/String;

    const-string v0, "io.reactivex:trampoline"

    sput-object v0, Lpb/h;->w0:Ljava/lang/String;

    const-string v0, "io.reactivex:new-thread"

    sput-object v0, Lpb/h;->v0:Ljava/lang/String;

    const-string v0, "io.reactivex:io"

    sput-object v0, Lpb/h;->u0:Ljava/lang/String;

    const-string v0, "io.reactivex:computation"

    sput-object v0, Lpb/h;->t0:Ljava/lang/String;

    const-string v0, "custom"

    sput-object v0, Lpb/h;->s0:Ljava/lang/String;

    const-string v0, "none"

    sput-object v0, Lpb/h;->r0:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public abstract value()Ljava/lang/String;
.end method
