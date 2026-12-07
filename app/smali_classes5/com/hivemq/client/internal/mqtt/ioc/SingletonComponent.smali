.class public interface abstract Lcom/hivemq/client/internal/mqtt/ioc/SingletonComponent;
.super Ljava/lang/Object;
.source "SingletonComponent.java"


# annotations
.annotation runtime Lcom/hivemq/client/internal/shaded/dagger/Component;
.end annotation

.annotation runtime Lcom/hivemq/client/internal/shaded/javax/inject/Singleton;
.end annotation


# static fields
.field public static final INSTANCE:Lcom/hivemq/client/internal/mqtt/ioc/SingletonComponent;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->create()Lcom/hivemq/client/internal/mqtt/ioc/SingletonComponent;

    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lcom/hivemq/client/internal/mqtt/ioc/SingletonComponent;->INSTANCE:Lcom/hivemq/client/internal/mqtt/ioc/SingletonComponent;

    .line 7
    return-void
.end method


# virtual methods
.method public abstract clientComponentBuilder()Lcom/hivemq/client/internal/mqtt/ioc/ClientComponent$Builder;
.end method
