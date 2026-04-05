package no.ntnu.idatt1002.demo.database;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.sql.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DBConnectionProviderTest {

  private MockedStatic<DriverManager> mockedDriverManager;

  @BeforeEach
  void setUp() {
    // Enable Mockito inline mock maker
    mockedDriverManager = Mockito.mockStatic(DriverManager.class);
  }

  @AfterEach
  void tearDown() {
    // Clear the static mock after each test method
    mockedDriverManager.close();
  }

  @Test
  void testCreateDBPositive() throws SQLException {
    String databaseURL = "jdbc:sqlite::resource:foodplanner";

    // Mocking DriverManager.getConnection(databaseURL)
    Connection connectionMock = mock(Connection.class);
    PreparedStatement preparedStatementMock = mock(PreparedStatement.class);
    Statement statementMock = mock(Statement.class);
    ResultSet resultSetMock = mock(ResultSet.class);

    when(preparedStatementMock.executeUpdate()).thenReturn(1); // Mocking executeUpdate() method
    when(statementMock.executeQuery(anyString())).thenReturn(resultSetMock); // Mocking executeQuery() method
    when(connectionMock.prepareStatement(anyString())).thenReturn(preparedStatementMock);
    when(connectionMock.createStatement()).thenReturn(statementMock); // Mocking createStatement() method
    when(DriverManager.getConnection(databaseURL)).thenReturn(connectionMock);

    // Testing createDB() method
    assertDoesNotThrow(() -> DBConnectionProvider.createDB());

    // Verify that executeStatement method is called
    verify(preparedStatementMock, times(5)).executeUpdate();
    verify(statementMock, times(1)).executeQuery(anyString());
    verify(resultSetMock, times(1)).next();
  }

  @Test
  void testGetConnection() throws SQLException {
    String databaseURL = "jdbc:sqlite::resource:foodplanner";

    // Mocking DriverManager.getConnection(databaseURL)
    Connection connectionMock = mock(Connection.class);
    when(DriverManager.getConnection(databaseURL)).thenReturn(connectionMock);

    // Testing getConnection() method
    assertNotNull(DBConnectionProvider.getConnection());
  }
}