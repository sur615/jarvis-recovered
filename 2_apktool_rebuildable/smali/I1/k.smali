.class public final LI1/k;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public final synthetic b:Lh1/o;


# direct methods
.method public constructor <init>(Lh1/o;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LI1/k;->b:Lh1/o;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 1

    new-instance p1, LI1/k;

    iget-object v0, p0, LI1/k;->b:Lh1/o;

    invoke-direct {p1, v0, p2}, LI1/k;-><init>(Lh1/o;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LI1/k;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LI1/k;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LI1/k;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    sget-object v0, Lc2/a;->b:Lc2/a;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, LI1/k;->b:Lh1/o;

    iget-object v0, p1, Lh1/o;->c:Ljava/lang/Object;

    check-cast v0, LG1/h;

    iget-object v0, v0, LG1/h;->d:Ljava/lang/Object;

    check-cast v0, Ll0/d;

    iget-object v0, v0, Ll0/d;->c:Ljava/lang/Object;

    check-cast v0, Lw2/n;

    check-cast v0, Lw2/v;

    invoke-virtual {v0}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    const/16 v1, 0x1e

    invoke-static {v0, v1}, LY1/i;->B0(Ljava/util/List;I)Ljava/util/List;

    move-result-object v0

    iget-object p1, p1, Lh1/o;->e:Ljava/lang/Object;

    check-cast p1, Lw2/v;

    invoke-virtual {p1, v0}, Lw2/v;->g(Ljava/lang/Object;)V

    invoke-virtual {p1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Preloaded "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " persistent turns into active memory."

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "MemoryManager"

    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1
.end method
