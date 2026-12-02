.class public final Ly2/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb2/g;


# instance fields
.field public final b:Ljava/lang/Integer;

.field public final c:Ljava/lang/ThreadLocal;

.field public final d:Ly2/z;


# direct methods
.method public constructor <init>(Ljava/lang/Integer;Ljava/lang/ThreadLocal;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ly2/y;->b:Ljava/lang/Integer;

    iput-object p2, p0, Ly2/y;->c:Ljava/lang/ThreadLocal;

    new-instance p1, Ly2/z;

    invoke-direct {p1, p2}, Ly2/z;-><init>(Ljava/lang/ThreadLocal;)V

    iput-object p1, p0, Ly2/y;->d:Ly2/z;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Ly2/y;->c:Ljava/lang/ThreadLocal;

    invoke-virtual {v0, p1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    return-void
.end method

.method public final d(Lb2/i;)Ljava/lang/Object;
    .locals 2

    iget-object p1, p0, Ly2/y;->c:Ljava/lang/ThreadLocal;

    invoke-virtual {p1}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Ly2/y;->b:Ljava/lang/Integer;

    invoke-virtual {p1, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    return-object v0
.end method

.method public final fold(Ljava/lang/Object;Lk2/p;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p2, p1, p0}, Lk2/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final get(Lb2/h;)Lb2/g;
    .locals 1

    iget-object v0, p0, Ly2/y;->d:Ly2/z;

    invoke-virtual {v0, p1}, Ly2/z;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    move-object p1, p0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return-object p1
.end method

.method public final getKey()Lb2/h;
    .locals 1

    iget-object v0, p0, Ly2/y;->d:Ly2/z;

    return-object v0
.end method

.method public final minusKey(Lb2/h;)Lb2/i;
    .locals 1

    iget-object v0, p0, Ly2/y;->d:Ly2/z;

    invoke-virtual {v0, p1}, Ly2/z;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    sget-object p1, Lb2/j;->b:Lb2/j;

    goto :goto_0

    :cond_0
    move-object p1, p0

    :goto_0
    return-object p1
.end method

.method public final plus(Lb2/i;)Lb2/i;
    .locals 0

    invoke-static {p0, p1}, LS2/a;->M(Lb2/g;Lb2/i;)Lb2/i;

    move-result-object p1

    return-object p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "ThreadLocal(value="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Ly2/y;->b:Ljava/lang/Integer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", threadLocal = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Ly2/y;->c:Ljava/lang/ThreadLocal;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
