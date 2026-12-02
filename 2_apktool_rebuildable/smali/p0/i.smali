.class public final Lp0/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo0/g;


# instance fields
.field public final b:Landroid/content/Context;

.field public final c:Ljava/lang/String;

.field public final d:Lo0/d;

.field public final e:LX1/g;

.field public f:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Lo0/d;)V
    .locals 1

    const-string v0, "context"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "callback"

    invoke-static {v0, p3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp0/i;->b:Landroid/content/Context;

    iput-object p2, p0, Lp0/i;->c:Ljava/lang/String;

    iput-object p3, p0, Lp0/i;->d:Lo0/d;

    new-instance p1, LC2/k;

    const/4 p2, 0x4

    invoke-direct {p1, p2, p0}, LC2/k;-><init>(ILjava/lang/Object;)V

    new-instance p2, LX1/g;

    invoke-direct {p2, p1}, LX1/g;-><init>(Lk2/a;)V

    iput-object p2, p0, Lp0/i;->e:LX1/g;

    return-void
.end method


# virtual methods
.method public final close()V
    .locals 2

    iget-object v0, p0, Lp0/i;->e:LX1/g;

    iget-object v0, v0, LX1/g;->c:Ljava/lang/Object;

    sget-object v1, LX1/i;->a:LX1/i;

    if-eq v0, v1, :cond_0

    iget-object v0, p0, Lp0/i;->e:LX1/g;

    invoke-virtual {v0}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp0/h;

    invoke-virtual {v0}, Lp0/h;->close()V

    :cond_0
    return-void
.end method

.method public final getDatabaseName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lp0/i;->c:Ljava/lang/String;

    return-object v0
.end method

.method public final getReadableDatabase()Lo0/b;
    .locals 2

    iget-object v0, p0, Lp0/i;->e:LX1/g;

    invoke-virtual {v0}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp0/h;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lp0/h;->a(Z)Lo0/b;

    move-result-object v0

    return-object v0
.end method

.method public final getWritableDatabase()Lo0/b;
    .locals 2

    iget-object v0, p0, Lp0/i;->e:LX1/g;

    invoke-virtual {v0}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp0/h;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lp0/h;->a(Z)Lo0/b;

    move-result-object v0

    return-object v0
.end method

.method public final setWriteAheadLoggingEnabled(Z)V
    .locals 2

    iget-object v0, p0, Lp0/i;->e:LX1/g;

    iget-object v0, v0, LX1/g;->c:Ljava/lang/Object;

    sget-object v1, LX1/i;->a:LX1/i;

    if-eq v0, v1, :cond_0

    iget-object v0, p0, Lp0/i;->e:LX1/g;

    invoke-virtual {v0}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp0/h;

    const-string v1, "sQLiteOpenHelper"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, p1}, Landroid/database/sqlite/SQLiteOpenHelper;->setWriteAheadLoggingEnabled(Z)V

    :cond_0
    iput-boolean p1, p0, Lp0/i;->f:Z

    return-void
.end method
