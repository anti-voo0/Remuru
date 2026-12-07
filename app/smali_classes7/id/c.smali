.class public interface abstract annotation Lid/c;
.super Ljava/lang/Object;
.source "UnknownThis.java"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->RUNTIME:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->TYPE_USE:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->TYPE_PARAMETER:Ljava/lang/annotation/ElementType;
    }
.end annotation

.annotation runtime Lnd/b0;
    value = {
        .enum Lnd/s;->NULL:Lnd/s;
    }
.end annotation

.annotation runtime Lnd/e;
    value = {
        .enum Lnd/i0;->LOWER_BOUND:Lnd/i0;
    }
.end annotation

.annotation runtime Lnd/f0;
    value = {}
.end annotation

.annotation runtime Lnd/h;
.end annotation

.annotation runtime Lnd/q;
.end annotation
