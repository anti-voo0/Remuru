.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueValidator;
.super Ljava/lang/Object;
.source "DefaultHeaders.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "ValueValidator"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field public static final NO_VALIDATION:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueValidator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueValidator<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueValidator$1;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueValidator$1;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueValidator;->NO_VALIDATION:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueValidator;

    .line 8
    return-void
.end method


# virtual methods
.method public abstract validate(Ljava/lang/Object;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;)V"
        }
    .end annotation
.end method
