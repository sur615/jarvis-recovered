.class public final synthetic Lp0/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/database/DatabaseErrorHandler;


# instance fields
.field public final synthetic a:Lo0/d;

.field public final synthetic b:Lp0/e;


# direct methods
.method public synthetic constructor <init>(Lo0/d;Lp0/e;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp0/f;->a:Lo0/d;

    iput-object p2, p0, Lp0/f;->b:Lp0/e;

    return-void
.end method


# virtual methods
.method public final onCorruption(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 3

    iget-object v0, p0, Lp0/f;->a:Lo0/d;

    const-string v1, "$callback"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v1, p0, Lp0/f;->b:Lp0/e;

    sget v2, Lp0/h;->h:I

    const-string v2, "dbObj"

    invoke-static {v2, p1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1, p1}, LS2/a;->B(Lp0/e;Landroid/database/sqlite/SQLiteDatabase;)Lp0/d;

    move-result-object p1

    invoke-virtual {v0, p1}, Lo0/d;->onCorruption(Lo0/b;)V

    return-void
.end method
