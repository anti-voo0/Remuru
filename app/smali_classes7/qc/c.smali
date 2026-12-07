.class public interface abstract annotation Lqc/c;
.super Ljava/lang/Object;
.source "Localized.java"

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
        .enum Ljava/lang/annotation/ElementType;->TYPE_USE:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->TYPE_PARAMETER:Ljava/lang/annotation/ElementType;
    }
.end annotation

.annotation runtime Lnd/b0;
    value = {
        .enum Lnd/s;->INT:Lnd/s;,
        .enum Lnd/s;->LONG:Lnd/s;,
        .enum Lnd/s;->FLOAT:Lnd/s;,
        .enum Lnd/s;->DOUBLE:Lnd/s;,
        .enum Lnd/s;->BOOLEAN:Lnd/s;
    }
.end annotation

.annotation runtime Lnd/f0;
    value = {
        Lqc/e;
    }
.end annotation
