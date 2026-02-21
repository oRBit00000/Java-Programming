CREATE DATABASE MOVIES
GO
USE MOVIES
GO

CREATE TABLE Movie
(
	IDMovie INT PRIMARY KEY IDENTITY,
	Title NVARCHAR(300),
	Link NVARCHAR(300),
	Description NVARCHAR(900),
	PicturePath NVARCHAR(90),
	PublishedDate NVARCHAR(90)
)
GO

CREATE PROCEDURE createMovie
	@Title NVARCHAR(300),
	@Link NVARCHAR(300),
	@Description NVARCHAR(900),
	@PicturePath NVARCHAR(90),
	@PublishedDate NVARCHAR(90),
	@IDMovie INT OUTPUT
AS 
BEGIN 
	INSERT INTO Movie VALUES(@Title, @Link, @Description, @PicturePath, @PublishedDate)
	SET @IDMovie = SCOPE_IDENTITY()
END
GO

CREATE PROCEDURE updateMovie
	@Title NVARCHAR(300),
	@Link NVARCHAR(300),
	@Description NVARCHAR(900),
	@PicturePath NVARCHAR(90),
	@PublishedDate NVARCHAR(90),
	@IDMovie INT
	 
AS 
BEGIN 
	UPDATE Movie SET 
		Title = @Title,
		Link = @Link,
		Description = @Description,
		PicturePath = @PicturePath,
		PublishedDate = @PublishedDate		
	WHERE 
		IDMovie = @IDMovie
END
GO


CREATE PROCEDURE deleteMovie
	@IDMovie INT	 
AS 
BEGIN 
	DELETE  
	FROM 
			Movie
	WHERE 
		IDMovie = @IDMovie
END
GO

CREATE PROCEDURE selectMovie
	@IDMovie INT
AS 
BEGIN 
	SELECT 
		* 
	FROM 
		Movie
	WHERE 
		IDMovie = @IDMovie
END
GO

CREATE PROCEDURE selectMovies
AS 
BEGIN 
	SELECT * FROM Movie
END
GO

CREATE PROCEDURE deleteAllMovies
AS
BEGIN
    SET NOCOUNT ON;
    
    -- Delete all records from the Movie table
    DELETE FROM Movie;
    
    -- Reset the identity column (if using SQL Server)
    DBCC CHECKIDENT ('Movie', RESEED, 0);
END 

GO

CREATE TABLE [User] (
	IDUser INT PRIMARY KEY IDENTITY,
	Username NVARCHAR(100) NOT NULL UNIQUE,
	[Password] NVARCHAR(100) NOT NULL, -- Plaintext for now; consider hashing
	Role NVARCHAR(20) NOT NULL CHECK (Role IN ('Administrator', 'User'))
)
GO

CREATE PROCEDURE registerUser
	@Username NVARCHAR(100),
	@Password NVARCHAR(100)
AS
BEGIN
	IF NOT EXISTS (SELECT 1 FROM [User] WHERE Username = @Username)
	BEGIN
		INSERT INTO [User] (Username, [Password], Role)
		VALUES (@Username, @Password, 'User')
	END
END
GO
CREATE PROCEDURE loginUser
	@Username NVARCHAR(100),
	@Password NVARCHAR(100)
AS
BEGIN
	SELECT IDUser, Username, [Password], Role
	FROM [User]
	WHERE Username = @Username AND [Password] = @Password
END
GO

CREATE PROCEDURE createDefaultAdmin
	@Username NVARCHAR(100),
	@Password NVARCHAR(100)
AS
BEGIN
	IF NOT EXISTS (SELECT 1 FROM [User] WHERE Username = @Username)
	BEGIN
		INSERT INTO [User] (Username, [Password], Role)
		VALUES (@Username, @Password, 'Administrator')
	END
END
GO

CREATE PROCEDURE selectUser
    @Username NVARCHAR(100)
AS
BEGIN
    SELECT IDUser, Username, [Password], Role
    FROM [User]
    WHERE Username = @Username
END
GO

CREATE PROCEDURE usernameExists
    @Username NVARCHAR(100)
AS
BEGIN
    IF EXISTS (SELECT 1 FROM [User] WHERE Username = @Username)
        SELECT 1 AS ExistsFlag
    ELSE
        SELECT 0 AS ExistsFlag
END
GO

EXEC createDefaultAdmin @Username = 'admin', @Password = 'admin123';