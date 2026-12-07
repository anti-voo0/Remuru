.class public interface abstract annotation Lcom/google/firebase/messaging/e$f$a;
.super Ljava/lang/Object;
.source "Constants.java"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/firebase/messaging/e$f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2609
    name = "a"
.end annotation


# static fields
.field public static final k0:Ljava/lang/String;

.field public static final l0:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "display"

    sput-object v0, Lcom/google/firebase/messaging/e$f$a;->l0:Ljava/lang/String;

    const-string v0, "data"

    sput-object v0, Lcom/google/firebase/messaging/e$f$a;->k0:Ljava/lang/String;

    return-void
.end method
