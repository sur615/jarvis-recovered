.class public final Ls1/k;
.super Ls1/j;
.source "SourceFile"


# instance fields
.field public final b:Lr1/n;


# direct methods
.method public constructor <init>(Lr1/n;Ljava/util/LinkedHashMap;)V
    .locals 0

    invoke-direct {p0, p2}, Ls1/j;-><init>(Ljava/util/LinkedHashMap;)V

    iput-object p1, p0, Ls1/k;->b:Lr1/n;

    return-void
.end method


# virtual methods
.method public final c()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Ls1/k;->b:Lr1/n;

    invoke-interface {v0}, Lr1/n;->i()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    return-object p1
.end method

.method public final e(Ljava/lang/Object;Lx1/a;Ls1/i;)V
    .locals 2

    iget-object v0, p3, Ls1/i;->i:Lp1/p;

    invoke-virtual {v0, p2}, Lp1/p;->a(Lx1/a;)Ljava/lang/Object;

    move-result-object p2

    if-nez p2, :cond_0

    iget-boolean v0, p3, Ls1/i;->l:Z

    if-nez v0, :cond_2

    :cond_0
    iget-object v0, p3, Ls1/i;->b:Ljava/lang/reflect/Field;

    iget-boolean v1, p3, Ls1/i;->f:Z

    if-eqz v1, :cond_1

    invoke-static {p1, v0}, Ls1/m;->b(Ljava/lang/Object;Ljava/lang/reflect/AccessibleObject;)V

    goto :goto_0

    :cond_1
    iget-boolean p3, p3, Ls1/i;->m:Z

    if-nez p3, :cond_3

    :goto_0
    invoke-virtual {v0, p1, p2}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_2
    return-void

    :cond_3
    const/4 p1, 0x0

    invoke-static {v0, p1}, Lu1/d;->d(Ljava/lang/reflect/AccessibleObject;Z)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Lp1/g;

    const-string p3, "Cannot set value of \'static final\' "

    invoke-static {p3, p1}, Lt/a;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p2
.end method
