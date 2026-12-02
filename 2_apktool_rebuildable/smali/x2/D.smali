.class public final Lx2/D;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw2/e;


# instance fields
.field public final b:Lb2/i;

.field public final c:Ljava/lang/Object;

.field public final d:Lx2/C;


# direct methods
.method public constructor <init>(Lw2/e;Lb2/i;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lx2/D;->b:Lb2/i;

    invoke-static {p2}, Ly2/a;->l(Lb2/i;)Ljava/lang/Object;

    move-result-object p2

    iput-object p2, p0, Lx2/D;->c:Ljava/lang/Object;

    new-instance p2, Lx2/C;

    const/4 v0, 0x0

    invoke-direct {p2, p1, v0}, Lx2/C;-><init>(Lw2/e;Lb2/d;)V

    iput-object p2, p0, Lx2/D;->d:Lx2/C;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lx2/D;->b:Lb2/i;

    iget-object v1, p0, Lx2/D;->c:Ljava/lang/Object;

    iget-object v2, p0, Lx2/D;->d:Lx2/C;

    invoke-static {v0, p1, v1, v2, p2}, Lx2/c;->b(Lb2/i;Ljava/lang/Object;Ljava/lang/Object;Lk2/p;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lc2/a;->b:Lc2/a;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1
.end method
