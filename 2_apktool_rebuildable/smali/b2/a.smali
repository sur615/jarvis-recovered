.class public abstract Lb2/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb2/g;


# instance fields
.field public final b:Lb2/h;


# direct methods
.method public constructor <init>(Lb2/h;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb2/a;->b:Lb2/h;

    return-void
.end method


# virtual methods
.method public final fold(Ljava/lang/Object;Lk2/p;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p2, p1, p0}, Lk2/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public get(Lb2/h;)Lb2/g;
    .locals 0

    invoke-static {p0, p1}, LS2/a;->v(Lb2/g;Lb2/h;)Lb2/g;

    move-result-object p1

    return-object p1
.end method

.method public final getKey()Lb2/h;
    .locals 1

    iget-object v0, p0, Lb2/a;->b:Lb2/h;

    return-object v0
.end method

.method public minusKey(Lb2/h;)Lb2/i;
    .locals 0

    invoke-static {p0, p1}, LS2/a;->H(Lb2/g;Lb2/h;)Lb2/i;

    move-result-object p1

    return-object p1
.end method

.method public final plus(Lb2/i;)Lb2/i;
    .locals 0

    invoke-static {p0, p1}, LS2/a;->M(Lb2/g;Lb2/i;)Lb2/i;

    move-result-object p1

    return-object p1
.end method
