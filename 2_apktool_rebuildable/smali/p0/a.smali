.class public final synthetic Lp0/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/database/sqlite/SQLiteDatabase$CursorFactory;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    iput p1, p0, Lp0/a;->a:I

    iput-object p2, p0, Lp0/a;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final newCursor(Landroid/database/sqlite/SQLiteDatabase;Landroid/database/sqlite/SQLiteCursorDriver;Ljava/lang/String;Landroid/database/sqlite/SQLiteQuery;)Landroid/database/Cursor;
    .locals 1

    iget p1, p0, Lp0/a;->a:I

    packed-switch p1, :pswitch_data_0

    iget-object p1, p0, Lp0/a;->b:Ljava/lang/Object;

    check-cast p1, Lp0/c;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p2, Landroid/database/sqlite/SQLiteCursorDriver;

    new-instance v0, Lp0/j;

    invoke-static {p4}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-direct {v0, p4}, Lp0/j;-><init>(Landroid/database/sqlite/SQLiteProgram;)V

    iget-object p1, p1, Lp0/c;->b:Lo0/i;

    invoke-interface {p1, v0}, Lo0/i;->bindTo(Lo0/h;)V

    new-instance p1, Landroid/database/sqlite/SQLiteCursor;

    invoke-direct {p1, p2, p3, p4}, Landroid/database/sqlite/SQLiteCursor;-><init>(Landroid/database/sqlite/SQLiteCursorDriver;Ljava/lang/String;Landroid/database/sqlite/SQLiteQuery;)V

    check-cast p1, Landroid/database/Cursor;

    return-object p1

    :pswitch_0
    iget-object p1, p0, Lp0/a;->b:Ljava/lang/Object;

    check-cast p1, Lo0/i;

    const-string v0, "$query"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lp0/j;

    invoke-static {p4}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-direct {v0, p4}, Lp0/j;-><init>(Landroid/database/sqlite/SQLiteProgram;)V

    invoke-interface {p1, v0}, Lo0/i;->bindTo(Lo0/h;)V

    new-instance p1, Landroid/database/sqlite/SQLiteCursor;

    invoke-direct {p1, p2, p3, p4}, Landroid/database/sqlite/SQLiteCursor;-><init>(Landroid/database/sqlite/SQLiteCursorDriver;Ljava/lang/String;Landroid/database/sqlite/SQLiteQuery;)V

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
