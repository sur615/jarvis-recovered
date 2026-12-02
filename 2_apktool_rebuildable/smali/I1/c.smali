.class public final LI1/c;
.super Landroidx/room/EntityInsertionAdapter;
.source "SourceFile"


# virtual methods
.method public final bind(Lo0/j;Ljava/lang/Object;)V
    .locals 3

    check-cast p2, LI1/j;

    iget-wide v0, p2, LI1/j;->a:J

    const/4 v2, 0x1

    invoke-interface {p1, v2, v0, v1}, Lo0/h;->bindLong(IJ)V

    const/4 v0, 0x2

    iget-object v1, p2, LI1/j;->b:Ljava/lang/String;

    if-nez v1, :cond_0

    invoke-interface {p1, v0}, Lo0/h;->bindNull(I)V

    goto :goto_0

    :cond_0
    invoke-interface {p1, v0, v1}, Lo0/h;->bindString(ILjava/lang/String;)V

    :goto_0
    const/4 v0, 0x3

    iget-object v1, p2, LI1/j;->c:Ljava/lang/String;

    if-nez v1, :cond_1

    invoke-interface {p1, v0}, Lo0/h;->bindNull(I)V

    goto :goto_1

    :cond_1
    invoke-interface {p1, v0, v1}, Lo0/h;->bindString(ILjava/lang/String;)V

    :goto_1
    const/4 v0, 0x4

    iget-object v1, p2, LI1/j;->d:Ljava/lang/String;

    if-nez v1, :cond_2

    invoke-interface {p1, v0}, Lo0/h;->bindNull(I)V

    goto :goto_2

    :cond_2
    invoke-interface {p1, v0, v1}, Lo0/h;->bindString(ILjava/lang/String;)V

    :goto_2
    const/4 v0, 0x5

    iget-object v1, p2, LI1/j;->e:Ljava/lang/String;

    if-nez v1, :cond_3

    invoke-interface {p1, v0}, Lo0/h;->bindNull(I)V

    goto :goto_3

    :cond_3
    invoke-interface {p1, v0, v1}, Lo0/h;->bindString(ILjava/lang/String;)V

    :goto_3
    const/4 v0, 0x6

    iget-wide v1, p2, LI1/j;->f:J

    invoke-interface {p1, v0, v1, v2}, Lo0/h;->bindLong(IJ)V

    return-void
.end method

.method public final createQuery()Ljava/lang/String;
    .locals 1

    const-string v0, "INSERT OR REPLACE INTO `memories` (`id`,`category`,`key`,`value`,`rawText`,`timestamp`) VALUES (nullif(?, 0),?,?,?,?,?)"

    return-object v0
.end method
