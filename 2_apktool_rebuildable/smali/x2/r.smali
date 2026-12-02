.class public final Lx2/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb2/i;


# instance fields
.field public final b:Ljava/lang/Throwable;

.field public final synthetic c:Lb2/i;


# direct methods
.method public constructor <init>(Lb2/i;Ljava/lang/Throwable;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lx2/r;->b:Ljava/lang/Throwable;

    iput-object p1, p0, Lx2/r;->c:Lb2/i;

    return-void
.end method


# virtual methods
.method public final fold(Ljava/lang/Object;Lk2/p;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lx2/r;->c:Lb2/i;

    invoke-interface {v0, p1, p2}, Lb2/i;->fold(Ljava/lang/Object;Lk2/p;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final get(Lb2/h;)Lb2/g;
    .locals 1

    iget-object v0, p0, Lx2/r;->c:Lb2/i;

    invoke-interface {v0, p1}, Lb2/i;->get(Lb2/h;)Lb2/g;

    move-result-object p1

    return-object p1
.end method

.method public final minusKey(Lb2/h;)Lb2/i;
    .locals 1

    iget-object v0, p0, Lx2/r;->c:Lb2/i;

    invoke-interface {v0, p1}, Lb2/i;->minusKey(Lb2/h;)Lb2/i;

    move-result-object p1

    return-object p1
.end method

.method public final plus(Lb2/i;)Lb2/i;
    .locals 1

    iget-object v0, p0, Lx2/r;->c:Lb2/i;

    invoke-interface {v0, p1}, Lb2/i;->plus(Lb2/i;)Lb2/i;

    move-result-object p1

    return-object p1
.end method
