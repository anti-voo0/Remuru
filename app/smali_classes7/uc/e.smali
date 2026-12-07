.class public interface abstract annotation Luc/e;
.super Ljava/lang/Object;
.source "Interned.java"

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
        .enum Lnd/s;->PRIMITIVE:Lnd/s;,
        .enum Lnd/s;->STRING:Lnd/s;
    }
.end annotation

.annotation runtime Lnd/e;
    typeKinds = {
        .enum Lnd/h0;->BOOLEAN:Lnd/h0;,
        .enum Lnd/h0;->BYTE:Lnd/h0;,
        .enum Lnd/h0;->CHAR:Lnd/h0;,
        .enum Lnd/h0;->DOUBLE:Lnd/h0;,
        .enum Lnd/h0;->FLOAT:Lnd/h0;,
        .enum Lnd/h0;->INT:Lnd/h0;,
        .enum Lnd/h0;->LONG:Lnd/h0;,
        .enum Lnd/h0;->SHORT:Lnd/h0;
    }
.end annotation

.annotation runtime Lnd/f0;
    value = {
        Luc/h;
    }
.end annotation
