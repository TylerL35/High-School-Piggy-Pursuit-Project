package data;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

import com.google.protobuf.ByteString;

/**
 * Represents data to be sent over a connection, useful for large data objects such as those with ArrayLists.
 * 
 * 
 * @author Larry
 *
 */
public class Data implements Serializable {

	/**
	 * Auto generated serial version UID
	 */
	private static final long serialVersionUID = 6632461413087395187L;

	private final DataType type;
	private ByteString byteString;

	public Data(DataType type, Serializable object) {
		this.type = type;
		try (ByteArrayOutputStream baos = new ByteArrayOutputStream();
				ObjectOutputStream oos = new ObjectOutputStream(baos);) {
			oos.writeObject(object);
			byteString = ByteString.copyFrom(baos.toByteArray());
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

	public DataType type() {
		return this.type;
	}

	public Object data() {
		try (ByteArrayInputStream bais = new ByteArrayInputStream(byteString.toByteArray());
				ObjectInputStream ois = new ObjectInputStream(bais);) {
			Object object = ois.readObject();
			if (type == DataType.UPDATE_PLAYER_RESPONSE) {
				assert (object instanceof UpdatePlayerResponse);
			} else if (type == DataType.UPDATE_OBSTACLE_RESPONSE) {
				assert (object instanceof UpdateObstacleResponse);
			}
			return object;
		} catch (IOException | ClassNotFoundException e) {
			throw new RuntimeException(e);
		}
	}
}
